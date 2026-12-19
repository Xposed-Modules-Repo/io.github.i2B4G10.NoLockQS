package com.example.nolockqs

import java.io.File

/**
 * Keeps NoLockQS out of a restart loop. Each start of a hooked process (System UI, or System
 * Framework, whose restart restarts the whole phone) is counted in a small file of that process's
 * own, before any hook goes in, and the count is cleared once the process has stayed up for a
 * while. After [maxQuickRestarts] starts in a row that didn't, whatever the cause, the module
 * stays out of that process: the phone then starts as if NoLockQS weren't installed, instead of
 * looping into a bootloop or a recovery prompt.
 *
 * It stays out until the app is updated or reinstalled (the module's APK changes), so a fixed
 * version gets a fresh start, and a loop is never retried on every boot.
 *
 * The file is in device-protected storage, which is readable before the first unlock.
 */
internal class StartupGuard(
    private val file: File,
    /** Identifies the installed module, such as its APK's path and time; a change resets the guard. */
    private val moduleStamp: String,
    private val maxQuickRestarts: Int,
) {
    /** Whether the last [enter] found the guard tripped. */
    var tripped: Boolean = false
        private set

    /** Consecutive quick starts, counting this one, as of the last [enter]. */
    var quickStarts: Int = 0
        private set

    /**
     * Counts this start. Returns true if the module may hook this process, false if it has
     * restarted too often too quickly and must stay out. Any error reading or writing the file
     * lets the module in, as before this guard existed.
     */
    fun enter(): Boolean {
        val (stamp, count) = read()
        val previous = if (stamp == moduleStamp) count else 0
        if (previous >= maxQuickRestarts) {
            tripped = true
            quickStarts = previous
            return false
        }
        quickStarts = previous + 1
        write(quickStarts)
        return true
    }

    /** The process stayed up: the next start counts from zero again. */
    fun markStable() {
        if (!tripped) write(0)
    }

    private fun read(): Pair<String, Int> = runCatching {
        val lines = file.readLines()
        lines[0] to lines[1].trim().toInt()
    }.getOrDefault("" to 0)

    private fun write(count: Int) {
        runCatching {
            file.parentFile?.mkdirs()
            val temp = File(file.path + ".tmp")
            temp.writeText("$moduleStamp\n$count\n")
            if (!temp.renameTo(file)) {
                file.writeText("$moduleStamp\n$count\n")
                temp.delete()
            }
        }
    }
}
