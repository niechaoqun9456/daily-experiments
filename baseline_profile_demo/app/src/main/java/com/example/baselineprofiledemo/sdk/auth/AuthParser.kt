package com.example.baselineprofiledemo.sdk.auth

import com.example.baselineprofiledemo.sdk.PayloadEngine

class AuthParser {
    fun parse(payload: String): List<AuthRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            AuthRecord(
                id = row.id,
                name = "auth-" + row.name,
                score = row.score xor 59,
                tags = row.tags + "auth",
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
