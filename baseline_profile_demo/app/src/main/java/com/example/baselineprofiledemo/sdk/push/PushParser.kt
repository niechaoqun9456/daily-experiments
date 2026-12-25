package com.example.baselineprofiledemo.sdk.push

import com.example.baselineprofiledemo.sdk.PayloadEngine

class PushParser {
    fun parse(payload: String): List<PushRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            PushRecord(
                id = row.id,
                name = "push-" + row.name,
                score = row.score xor 55,
                tags = row.tags + "push",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 55
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 55)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
