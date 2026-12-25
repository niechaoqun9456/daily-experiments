package com.example.baselineprofiledemo.sdk.analytics

import com.example.baselineprofiledemo.sdk.PayloadEngine

class AnalyticsParser {
    fun parse(payload: String): List<AnalyticsRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            AnalyticsRecord(
                id = row.id,
                name = "analytics-" + row.name,
                score = row.score xor 54,
                tags = row.tags + "analytics",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 54
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 54)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
