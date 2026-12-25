package com.example.baselineprofiledemo.sdk.notify

import com.example.baselineprofiledemo.sdk.PayloadEngine

class NotifyParser {
    fun parse(payload: String): List<NotifyRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            NotifyRecord(
                id = row.id,
                name = "notify-" + row.name,
                score = row.score xor 82,
                tags = row.tags + "notify",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 82
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 82)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
