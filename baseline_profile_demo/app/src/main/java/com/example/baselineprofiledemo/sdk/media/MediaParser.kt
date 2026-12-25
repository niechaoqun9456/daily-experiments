package com.example.baselineprofiledemo.sdk.media

import com.example.baselineprofiledemo.sdk.PayloadEngine

class MediaParser {
    fun parse(payload: String): List<MediaRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            MediaRecord(
                id = row.id,
                name = "media-" + row.name,
                score = row.score xor 45,
                tags = row.tags + "media",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 45
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 45)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
