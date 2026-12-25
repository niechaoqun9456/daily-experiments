package com.example.baselineprofiledemo.sdk.config

import com.example.baselineprofiledemo.sdk.PayloadEngine

class ConfigParser {
    fun parse(payload: String): List<ConfigRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            ConfigRecord(
                id = row.id,
                name = "config-" + row.name,
                score = row.score xor 87,
                tags = row.tags + "config",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 87
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 87)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
