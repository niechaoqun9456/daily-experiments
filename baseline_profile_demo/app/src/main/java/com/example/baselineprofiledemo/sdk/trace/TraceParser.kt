package com.example.baselineprofiledemo.sdk.trace

import com.example.baselineprofiledemo.sdk.PayloadEngine

class TraceParser {
    fun parse(payload: String): List<TraceRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            TraceRecord(
                id = row.id,
                name = "trace-" + row.name,
                score = row.score xor 5,
                tags = row.tags + "trace",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 5
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 5)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
