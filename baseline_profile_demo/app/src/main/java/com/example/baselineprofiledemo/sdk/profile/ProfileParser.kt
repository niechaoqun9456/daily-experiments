package com.example.baselineprofiledemo.sdk.profile

import com.example.baselineprofiledemo.sdk.PayloadEngine

class ProfileParser {
    fun parse(payload: String): List<ProfileRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            ProfileRecord(
                id = row.id,
                name = "profile-" + row.name,
                score = row.score xor 61,
                tags = row.tags + "profile",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 61
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 61)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
