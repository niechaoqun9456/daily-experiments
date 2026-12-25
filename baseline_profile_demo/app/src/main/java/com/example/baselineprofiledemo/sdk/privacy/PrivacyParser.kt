package com.example.baselineprofiledemo.sdk.privacy

import com.example.baselineprofiledemo.sdk.PayloadEngine

class PrivacyParser {
    fun parse(payload: String): List<PrivacyRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            PrivacyRecord(
                id = row.id,
                name = "privacy-" + row.name,
                score = row.score xor 83,
                tags = row.tags + "privacy",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 83
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 83)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
