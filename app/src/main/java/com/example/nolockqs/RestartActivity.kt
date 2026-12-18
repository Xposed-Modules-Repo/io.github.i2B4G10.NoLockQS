package com.example.nolockqs

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.os.Process

/**
 * Restarts the app's process. It runs in a process of its own: it ends the app's process, then
 * opens the screen that asked for the restart in a fresh one. Used when System UI started the app
 * before the first unlock (see [NoLockApplication.startedBeforeUnlock]).
 */
class RestartActivity : Activity() {

    companion object {
        /** The end of this activity's process name, as set in the manifest. */
        const val PROCESS_SUFFIX = ":restart"

        private const val EXTRA_PID = "pid"
        private const val EXTRA_INTENT = "intent"

        /** Restarts the app's process and opens [activity]'s screen again, with its intent. */
        fun restart(activity: Activity) {
            activity.startActivity(
                Intent(activity, RestartActivity::class.java)
                    .putExtra(EXTRA_PID, Process.myPid())
                    .putExtra(EXTRA_INTENT, Intent(activity.intent))
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
            )
            activity.finish()
            Runtime.getRuntime().exit(0)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pid = intent.getIntExtra(EXTRA_PID, -1)
        if (pid > 0 && pid != Process.myPid()) Process.killProcess(pid)
        val target = intent.getParcelableExtra(EXTRA_INTENT, Intent::class.java)
            ?: Intent(this, MainActivity::class.java)
        startActivity(target.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK))
        finish()
        Runtime.getRuntime().exit(0)
    }
}
