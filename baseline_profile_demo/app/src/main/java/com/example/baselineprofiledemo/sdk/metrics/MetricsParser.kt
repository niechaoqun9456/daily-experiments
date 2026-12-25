package com.example.baselineprofiledemo.sdk.metrics

import com.example.baselineprofiledemo.sdk.PayloadEngine

class MetricsParser {
    fun parse(payload: String): List<MetricsRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            MetricsRecord(
                id = row.id,
                name = "metrics-" + row.name,
                score = row.score xor 27,
                tags = row.tags + "metrics",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 27
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 27)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
