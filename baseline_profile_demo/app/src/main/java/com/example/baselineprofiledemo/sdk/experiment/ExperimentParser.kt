package com.example.baselineprofiledemo.sdk.experiment

import com.example.baselineprofiledemo.sdk.PayloadEngine

class ExperimentParser {
    fun parse(payload: String): List<ExperimentRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            ExperimentRecord(
                id = row.id,
                name = "experiment-" + row.name,
                score = row.score xor 44,
                tags = row.tags + "experiment",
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
