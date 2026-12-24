package com.example.anrdemo

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

class AnrTriggersTest {

    @Test
    fun mainBlockDurationExceedsInputAnrTimeout() {
        assertTrue(AnrTriggers.MAIN_BLOCK_MS > 15_000L)
        assertEquals(22_000L, AnrTriggers.MAIN_BLOCK_MS)
    }

    @Test
    fun deadlockLeavesMainAndWorkerBlockedOnOppositeLocks() {
        val lockA = LockA()
        val lockB = LockB()
        val finished = AtomicReference(false)
        val started = CountDownLatch(1)

        val mainStandIn = Thread({
            started.countDown()
            AnrTriggers.deadlockMainThread(
                lockA = lockA,
                lockB = lockB,
                workerReady = CountDownLatch(1),
                mainHoldsA = CountDownLatch(1),
            )
            finished.set(true)
        }, "main-stand-in")
        mainStandIn.isDaemon = true
        mainStandIn.start()

        assertTrue(started.await(2, TimeUnit.SECONDS))
        mainStandIn.join(1_500)
        assertTrue("deadlock should keep the caller blocked", mainStandIn.isAlive)
        assertEquals(false, finished.get())

        val worker = findThread(AnrTriggers.WORKER_THREAD_NAME)
        requireNotNull(worker) { "worker thread ${AnrTriggers.WORKER_THREAD_NAME} should exist" }
        assertEquals(Thread.State.BLOCKED, mainStandIn.state)
        assertEquals(Thread.State.BLOCKED, worker.state)
    }

    private fun findThread(name: String): Thread? {
        val deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(2)
        while (System.nanoTime() < deadline) {
            Thread.getAllStackTraces().keys.firstOrNull { it.name == name }?.let { thread ->
                if (thread.state == Thread.State.BLOCKED) return thread
            }
            Thread.sleep(20)
        }
        return Thread.getAllStackTraces().keys.firstOrNull { it.name == name }
    }
}
