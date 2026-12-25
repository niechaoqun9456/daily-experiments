package com.example.baselineprofiledemo.sdk.search

import com.example.baselineprofiledemo.sdk.PayloadEngine

class SearchParser {
    fun parse(payload: String): List<SearchRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            SearchRecord(
                id = row.id,
                name = "search-" + row.name,
                score = row.score xor 84,
                tags = row.tags + "search",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 84
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 84)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
