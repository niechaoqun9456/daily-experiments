package com.example.baselineprofiledemo.sdk.review

import com.example.baselineprofiledemo.sdk.PayloadEngine

class ReviewParser {
    fun parse(payload: String): List<ReviewRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            ReviewRecord(
                id = row.id,
                name = "review-" + row.name,
                score = row.score xor 20,
                tags = row.tags + "review",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 20
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 20)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
