package com.example.baselineprofiledemo.sdk.feed

import com.example.baselineprofiledemo.sdk.PayloadEngine

class FeedParser {
    fun parse(payload: String): List<FeedRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            FeedRecord(
                id = row.id,
                name = "feed-" + row.name,
                score = row.score xor 13,
                tags = row.tags + "feed",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 13
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 13)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
