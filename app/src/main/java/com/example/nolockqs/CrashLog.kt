package com.example.nolockqs

import android.content.Context
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import androidx.core.content.edit
import androidx.core.net.toUri
import org.json.JSONArray
import org.json.JSONObject

/**
 * Errors in NoLockQS's own code, in System UI, System Framework (see [Reports.ACTION_CRASH]) or
 * the app, kept until the user reports or clears them. Nothing leaves the phone on its own: a
 * report opens a prefilled GitHub issue that the user reads and submits themselves, and the
 * repository's workflow groups the same crash into one issue. It lives in device-protected
 * storage, like [AttemptLog], so a crash before the first unlock is kept too.
 */
class CrashLog(context: Context) {

    /** One distinct crash: the same stack trace seen [count] times, the last at [time]. */
    data class Crash(
        val time: Long,
        val process: String,
        val where: String,
        val version: String,
        val trace: String,
        val count: Int,
    ) {
        /** The exception's class, without its package, such as "NullPointerException". */
        val exception: String
            get() = trace.lineSequence().firstOrNull().orEmpty().substringBefore(':').substringAfterLast('.').trim()

        /** The first frame in NoLockQS's own code, such as "NoLockXposedModule.startQuickSettingsGuard". */
        val ownFrame: String?
            get() = trace.lineSequence().map { it.trim() }.filter { it.startsWith("at ") }
                .map { it.removePrefix("at ").substringBefore('(') }
                .firstOrNull { Reports.isOwnClass(it) }
                ?.let { "${it.substringBeforeLast('.').substringAfterLast('.')}.${it.substringAfterLast('.')}" }
    }

    private companion object {
        const val FILE = "crash_log"
        const val KEY_ENTRIES = "entries"

        /** The oldest crashes are dropped beyond this many. */
        const val MAX_ENTRIES = 20

        const val ISSUE_URL = "https://github.com/2B-4G10/NoLockQS/issues/new"

        /** The issue form in .github/ISSUE_TEMPLATE; its field ids are the URL's parameters. */
        const val ISSUE_TEMPLATE = "crash_report.yml"

        /**
         * GitHub refuses longer links; the trace is shortened to fit, from its end, so the
         * exception and the frames that identify it stay.
         */
        const val MAX_URL_CHARS = 7_500
    }

    private val appContext = context.applicationContext

    val prefs: SharedPreferences =
        context.createDeviceProtectedStorageContext().getSharedPreferences(FILE, Context.MODE_PRIVATE)

    /** All crashes, newest first. */
    fun crashes(): List<Crash> = runCatching {
        val array = JSONArray(prefs.getString(KEY_ENTRIES, null) ?: "[]")
        (0 until array.length()).map { i ->
            val o = array.getJSONObject(i)
            Crash(
                o.getLong("time"), o.getString("process"), o.optString("where"),
                o.optString("version"), o.getString("trace"), o.optInt("count", 1),
            )
        }
    }.getOrDefault(emptyList()).sortedByDescending { it.time }

    /**
     * Records a crash; the same trace again only counts up. [commit] writes it before returning,
     * for a process that is about to die.
     */
    fun add(time: Long, process: String, where: String, trace: String, commit: Boolean = false) {
        val crashes = crashes()
        val same = crashes.firstOrNull { it.process == process && it.trace == trace }
        val updated = if (same != null) {
            crashes.map { if (it === same) it.copy(time = time, where = where, version = appVersion(), count = it.count + 1) else it }
        } else {
            (listOf(Crash(time, process, where, appVersion(), trace, 1)) + crashes).take(MAX_ENTRIES)
        }
        val array = JSONArray()
        updated.forEach {
            array.put(
                JSONObject().put("time", it.time).put("process", it.process).put("where", it.where)
                    .put("version", it.version).put("trace", it.trace).put("count", it.count),
            )
        }
        prefs.edit(commit = commit) { putString(KEY_ENTRIES, array.toString()) }
    }

    fun clear() = prefs.edit { remove(KEY_ENTRIES) }

    /**
     * The link that opens [crash] as a new GitHub issue, every field filled in. Nothing is sent
     * until the user submits it there.
     */
    fun issueUrl(crash: Crash): Uri {
        val title = "Crash: ${crash.exception}" + (crash.ownFrame?.let { " in $it" } ?: "")
        fun build(trace: String): Uri = ISSUE_URL.toUri().buildUpon()
            .appendQueryParameter("template", ISSUE_TEMPLATE)
            .appendQueryParameter("title", title)
            .appendQueryParameter("version", crash.version)
            .appendQueryParameter("android", "${Build.VERSION.RELEASE} (SDK ${Build.VERSION.SDK_INT}), build ${Build.ID}")
            .appendQueryParameter("device", "${Build.MANUFACTURER} ${Build.MODEL} (${Build.DEVICE})")
            .appendQueryParameter("process", processLabel(crash.process))
            .appendQueryParameter("where", crash.where)
            .appendQueryParameter("count", crash.count.toString())
            .appendQueryParameter("trace", trace)
            .build()
        var lines = crash.trace.lines()
        var url = build(crash.trace)
        while (url.toString().length > MAX_URL_CHARS && lines.size > 2) {
            lines = lines.dropLast(maxOf(1, lines.size / 10))
            url = build((lines + "\t... (shortened to fit the link)").joinToString("\n"))
        }
        return url
    }

    private fun processLabel(process: String): String = when (process) {
        Reports.PROCESS_SYSTEM_UI -> "System UI"
        Reports.PROCESS_SYSTEM_SERVER -> "System Framework"
        else -> "NoLockQS app"
    }

    private fun appVersion(): String = runCatching {
        appContext.packageManager.getPackageInfo(appContext.packageName, PackageManager.PackageInfoFlags.of(0)).versionName
    }.getOrNull().orEmpty()
}
