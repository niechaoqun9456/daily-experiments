package com.example.baselineprofiledemo.sdk.risk

import com.example.baselineprofiledemo.sdk.PayloadEngine

class RiskParser {
    fun parse(payload: String): List<RiskRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            RiskRecord(
                id = row.id,
                name = "risk-" + row.name,
                score = row.score xor 36,
                tags = row.tags + "risk",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 36
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 36)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
