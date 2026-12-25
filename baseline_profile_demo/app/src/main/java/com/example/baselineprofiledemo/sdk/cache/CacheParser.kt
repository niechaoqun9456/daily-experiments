package com.example.baselineprofiledemo.sdk.cache

import com.example.baselineprofiledemo.sdk.PayloadEngine

class CacheParser {
    fun parse(payload: String): List<CacheRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            CacheRecord(
                id = row.id,
                name = "cache-" + row.name,
                score = row.score xor 74,
                tags = row.tags + "cache",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 74
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 74)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
