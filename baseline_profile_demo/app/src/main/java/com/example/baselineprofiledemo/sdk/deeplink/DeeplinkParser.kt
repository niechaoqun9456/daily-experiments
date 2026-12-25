package com.example.baselineprofiledemo.sdk.deeplink

import com.example.baselineprofiledemo.sdk.PayloadEngine

class DeeplinkParser {
    fun parse(payload: String): List<DeeplinkRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            DeeplinkRecord(
                id = row.id,
                name = "deeplink-" + row.name,
                score = row.score xor 39,
                tags = row.tags + "deeplink",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 39
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 39)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
