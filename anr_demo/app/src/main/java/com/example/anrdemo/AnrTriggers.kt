package com.example.anrdemo

/**
 * Named monitors so ANR traces show lockA / lockB instead of anonymous Object ids.
 */
class LockA
class LockB

object AnrTriggers {
    // This API 37 emulator reports dispatchingTimeout=15000ms, so 12s is not enough.
    const val MAIN_BLOCK_MS = 22_000L
    const val WORKER_THREAD_NAME = "AnrDeadlockWorker"

    fun blockMainThread(durationMs: Long = MAIN_BLOCK_MS) {
        Thread.sleep(durationMs)
    }

    /**
     * Classic AB-BA deadlock:
     * - main holds lockA and waits for lockB
     * - worker holds lockB and waits for lockA
     *
     * Latches remove the race so the deadlock is deterministic.
     */
    fun deadlockMainThread(
        lockA: LockA,
        lockB: LockB,
        workerReady: java.util.concurrent.CountDownLatch,
        mainHoldsA: java.util.concurrent.CountDownLatch,
    ) {
        val worker = Thread({
            synchronized(lockB) {
                workerReady.countDown()
                mainHoldsA.await()
                synchronized(lockA) {
                    // Unreachable while main holds lockA.
                }
            }
        }, WORKER_THREAD_NAME)
        worker.isDaemon = true
        worker.start()

        synchronized(lockA) {
            workerReady.await()
            mainHoldsA.countDown()
            synchronized(lockB) {
                // Unreachable while worker holds lockB.
            }
        }
    }
}
