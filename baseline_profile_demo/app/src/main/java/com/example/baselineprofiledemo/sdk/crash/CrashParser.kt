package com.example.baselineprofiledemo.sdk.crash

import com.example.baselineprofiledemo.sdk.PayloadEngine

class CrashParser {
    fun parse(payload: String): List<CrashRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            CrashRecord(
                id = row.id,
                name = "crash-" + row.name,
                score = row.score xor 27,
                tags = row.tags + "crash",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 27
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 27)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
