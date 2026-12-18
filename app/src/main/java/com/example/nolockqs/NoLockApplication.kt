package com.example.nolockqs

import android.app.Application
import android.content.SharedPreferences
import android.os.Handler
import android.os.Looper
import android.os.UserManager
import io.github.libxposed.service.XposedService
import io.github.libxposed.service.XposedServiceHelper

/**
 * Connects to the Xposed framework's service, which stores the feature switches where the hooks
 * in System UI and System Framework can read them. The framework only connects while NoLockQS is
 * enabled in it.
 */
class NoLockApplication : Application(), XposedServiceHelper.OnServiceListener {

    /** The framework's copy of the feature switches, or null while it isn't connected. */
    var featureSettings: SharedPreferences? = null
        private set

    /** The packages NoLockQS is enabled for in the framework, or null while it isn't connected. */
    var scope: List<String>? = null
        private set

    /** Runs on the main thread whenever [featureSettings] or [scope] change. */
    var onFeatureSettingsChanged: (() -> Unit)? = null

    private val mainHandler = Handler(Looper.getMainLooper())

    private var service: XposedService? = null

    /**
     * True when System UI started this process before the first unlock after a restart: the
     * alerts receiver runs then too. Such a process can't read the theme and never gets the
     * framework's service, so [MainActivity] restarts it once the screens are opened.
     */
    var startedBeforeUnlock = false
        private set

    override fun onCreate() {
        super.onCreate()
        if (getProcessName().endsWith(RestartActivity.PROCESS_SUFFIX)) return
        recordCrashes()
        startedBeforeUnlock = !getSystemService(UserManager::class.java).isUserUnlocked
        // The theme's storage can't be read before the first unlock; Android keeps the app's
        // theme itself meanwhile, and a process started then is restarted before it shows anything.
        if (!startedBeforeUnlock) AppTheme.apply(this)
        XposedServiceHelper.registerListener(this)
    }

    /**
     * Keeps a crash of the app itself in [CrashLog], so it can be reported from the app next time,
     * then lets Android's own handler end the process as before.
     */
    private fun recordCrashes() {
        val previous = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, error ->
            runCatching {
                CrashLog(this).add(
                    System.currentTimeMillis(), Reports.PROCESS_APP, "uncaught on thread ${thread.name}",
                    error.stackTraceToString().take(Reports.MAX_TRACE_CHARS), commit = true,
                )
            }
            if (previous != null) {
                previous.uncaughtException(thread, error)
            } else {
                android.os.Process.killProcess(android.os.Process.myPid())
                kotlin.system.exitProcess(10)
            }
        }
    }

    override fun onServiceBind(service: XposedService) {
        val settings = runCatching { service.getRemotePreferences(FeatureSettings.GROUP) }.getOrNull()
        val scope = runCatching { service.scope }.getOrNull()
        mainHandler.post {
            this.service = service
            featureSettings = settings
            this.scope = scope
            onFeatureSettingsChanged?.invoke()
        }
    }

    override fun onServiceDied(service: XposedService) {
        mainHandler.post {
            this.service = null
            featureSettings = null
            scope = null
            onFeatureSettingsChanged?.invoke()
        }
    }

    /**
     * Asks the framework to add [packages] to the scope; it asks the user to confirm. [onResult]
     * runs on the main thread with null once they are added, or with the framework's reason.
     */
    fun requestScope(packages: List<String>, onResult: (String?) -> Unit) {
        val service = service ?: return onResult("")
        val listener = object : XposedService.OnScopeEventListener {
            override fun onScopeRequestApproved(approved: List<String>) {
                val scope = runCatching { service.scope }.getOrNull()
                mainHandler.post {
                    this@NoLockApplication.scope = scope
                    onFeatureSettingsChanged?.invoke()
                    onResult(null)
                }
            }

            override fun onScopeRequestFailed(message: String) {
                mainHandler.post { onResult(message) }
            }
        }
        runCatching { service.requestScope(packages, listener) }
            .onFailure { failure -> onResult(failure.message.orEmpty()) }
    }
}
