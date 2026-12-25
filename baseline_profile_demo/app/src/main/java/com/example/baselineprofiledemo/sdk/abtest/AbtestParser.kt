package com.example.baselineprofiledemo.sdk.abtest

import com.example.baselineprofiledemo.sdk.PayloadEngine

class AbtestParser {
    fun parse(payload: String): List<AbtestRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            AbtestRecord(
                id = row.id,
                name = "abtest-" + row.name,
                score = row.score xor 75,
                tags = row.tags + "abtest",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 75
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 75)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
