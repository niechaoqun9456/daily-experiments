package com.example.baselineprofiledemo.sdk.update

import com.example.baselineprofiledemo.sdk.PayloadEngine

class UpdateParser {
    fun parse(payload: String): List<UpdateRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            UpdateRecord(
                id = row.id,
                name = "update-" + row.name,
                score = row.score xor 79,
                tags = row.tags + "update",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 79
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 79)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
