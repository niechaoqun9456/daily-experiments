package com.example.baselineprofiledemo.sdk.share

import com.example.baselineprofiledemo.sdk.PayloadEngine

class ShareParser {
    fun parse(payload: String): List<ShareRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            ShareRecord(
                id = row.id,
                name = "share-" + row.name,
                score = row.score xor 5,
                tags = row.tags + "share",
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
