package com.example.baselineprofiledemo

import com.example.baselineprofiledemo.sdk.PayloadEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PayloadEngineTest {

    @Test
    fun parseRecordsReadsStructuredPayload() {
        val payload = PayloadEngine.buildPayload(5)
        val rows = PayloadEngine.parseRecords(payload)
        assertEquals(5, rows.size)
        assertEquals(0, rows[0].id)
        assertEquals("item-0", rows[0].name)
        assertEquals(listOf("core", "mod0", "bucket0"), rows[0].tags)
        assertEquals(4, rows[4].id)
    }

    @Test
    fun mixIsDeterministicAndSensitiveToInput() {
        val a = PayloadEngine.mix("analytics", 7, 8)
        val b = PayloadEngine.mix("analytics", 7, 8)
        val c = PayloadEngine.mix("analytics", 8, 8)
        assertEquals(a, b)
        assertTrue(a != c)
    }
}
