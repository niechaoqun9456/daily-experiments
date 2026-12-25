package com.example.baselineprofiledemo.sdk.theme

import com.example.baselineprofiledemo.sdk.PayloadEngine

class ThemeParser {
    fun parse(payload: String): List<ThemeRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            ThemeRecord(
                id = row.id,
                name = "theme-" + row.name,
                score = row.score xor 81,
                tags = row.tags + "theme",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 81
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 81)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
