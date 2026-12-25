package com.example.baselineprofiledemo

import android.os.Process
import android.os.SystemClock
import android.util.Log

/**
 * Process-wide cold-start timestamps. All values are elapsedRealtime millis.
 */
object StartupTrace {
    const val TAG = "BaselineProfileDemo"

    @Volatile var processStartMs: Long = Process.getStartElapsedRealtime()
        private set
    @Volatile var appOnCreateStartMs: Long = 0L
        private set
    @Volatile var appOnCreateEndMs: Long = 0L
        private set
    @Volatile var activityOnCreateStartMs: Long = 0L
        private set
    @Volatile var activityOnCreateEndMs: Long = 0L
        private set
    @Volatile var firstFrameMs: Long = 0L
        private set

    fun markAppOnCreateStart() {
        processStartMs = Process.getStartElapsedRealtime()
        appOnCreateStartMs = SystemClock.elapsedRealtime()
        log("app_onCreate_start", appOnCreateStartMs)
    }

    fun markAppOnCreateEnd() {
        appOnCreateEndMs = SystemClock.elapsedRealtime()
        log("app_onCreate_end", appOnCreateEndMs)
    }

    fun markActivityOnCreateStart() {
        activityOnCreateStartMs = SystemClock.elapsedRealtime()
        log("activity_onCreate_start", activityOnCreateStartMs)
    }

    fun markActivityOnCreateEnd() {
        activityOnCreateEndMs = SystemClock.elapsedRealtime()
        log("activity_onCreate_end", activityOnCreateEndMs)
    }

    fun markFirstFrame() {
        if (firstFrameMs != 0L) return
        firstFrameMs = SystemClock.elapsedRealtime()
        log("first_frame", firstFrameMs)
        Log.i(TAG, summaryLine())
    }

    fun snapshot(): StartupSnapshot {
        return StartupSnapshot(
            processToAppMs = delta(processStartMs, appOnCreateStartMs),
            appOnCreateMs = delta(appOnCreateStartMs, appOnCreateEndMs),
            appToActivityMs = delta(appOnCreateEndMs, activityOnCreateStartMs),
            activityOnCreateMs = delta(activityOnCreateStartMs, activityOnCreateEndMs),
            activityToFirstFrameMs = delta(activityOnCreateEndMs, firstFrameMs),
            totalToFirstFrameMs = delta(processStartMs, firstFrameMs),
        )
    }

    fun summaryLine(): String {
        val snap = snapshot()
        return "COLD_START total=${snap.totalToFirstFrameMs}ms " +
            "process_to_app=${snap.processToAppMs}ms " +
            "app_onCreate=${snap.appOnCreateMs}ms " +
            "app_to_activity=${snap.appToActivityMs}ms " +
            "activity_onCreate=${snap.activityOnCreateMs}ms " +
            "to_first_frame=${snap.activityToFirstFrameMs}ms"
    }

    private fun log(event: String, elapsedMs: Long) {
        Log.i(TAG, "$event t=${elapsedMs} since_process=${elapsedMs - processStartMs}ms")
    }

    private fun delta(start: Long, end: Long): Long {
        if (start == 0L || end == 0L) return -1L
        return (end - start).coerceAtLeast(0L)
    }
}

data class StartupSnapshot(
    val processToAppMs: Long,
    val appOnCreateMs: Long,
    val appToActivityMs: Long,
    val activityOnCreateMs: Long,
    val activityToFirstFrameMs: Long,
    val totalToFirstFrameMs: Long,
)
