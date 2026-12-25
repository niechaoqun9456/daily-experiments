package com.example.baselineprofiledemo.sdk.storage

import com.example.baselineprofiledemo.sdk.PayloadEngine

class StorageParser {
    fun parse(payload: String): List<StorageRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            StorageRecord(
                id = row.id,
                name = "storage-" + row.name,
                score = row.score xor 52,
                tags = row.tags + "storage",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 52
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 52)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
