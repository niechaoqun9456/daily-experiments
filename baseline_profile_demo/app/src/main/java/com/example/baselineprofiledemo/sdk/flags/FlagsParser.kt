package com.example.baselineprofiledemo.sdk.flags

import com.example.baselineprofiledemo.sdk.PayloadEngine

class FlagsParser {
    fun parse(payload: String): List<FlagsRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            FlagsRecord(
                id = row.id,
                name = "flags-" + row.name,
                score = row.score xor 50,
                tags = row.tags + "flags",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 50
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 50)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
