package com.example.baselineprofiledemo.sdk.badge

import com.example.baselineprofiledemo.sdk.PayloadEngine

class BadgeParser {
    fun parse(payload: String): List<BadgeRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            BadgeRecord(
                id = row.id,
                name = "badge-" + row.name,
                score = row.score xor 8,
                tags = row.tags + "badge",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 8
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 8)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
