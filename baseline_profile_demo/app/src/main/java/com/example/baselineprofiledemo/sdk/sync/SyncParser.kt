package com.example.baselineprofiledemo.sdk.sync

import com.example.baselineprofiledemo.sdk.PayloadEngine

class SyncParser {
    fun parse(payload: String): List<SyncRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            SyncRecord(
                id = row.id,
                name = "sync-" + row.name,
                score = row.score xor 93,
                tags = row.tags + "sync",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 93
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 93)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
