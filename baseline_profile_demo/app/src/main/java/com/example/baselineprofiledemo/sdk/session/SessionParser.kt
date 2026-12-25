package com.example.baselineprofiledemo.sdk.session

import com.example.baselineprofiledemo.sdk.PayloadEngine

class SessionParser {
    fun parse(payload: String): List<SessionRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            SessionRecord(
                id = row.id,
                name = "session-" + row.name,
                score = row.score xor 44,
                tags = row.tags + "session",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 44
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 44)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
