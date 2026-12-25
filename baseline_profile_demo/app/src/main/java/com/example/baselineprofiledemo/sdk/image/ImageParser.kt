package com.example.baselineprofiledemo.sdk.image

import com.example.baselineprofiledemo.sdk.PayloadEngine

class ImageParser {
    fun parse(payload: String): List<ImageRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            ImageRecord(
                id = row.id,
                name = "image-" + row.name,
                score = row.score xor 59,
                tags = row.tags + "image",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 59
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 59)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
