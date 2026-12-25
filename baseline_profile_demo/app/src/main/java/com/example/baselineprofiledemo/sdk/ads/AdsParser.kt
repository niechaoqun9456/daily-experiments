package com.example.baselineprofiledemo.sdk.ads

import com.example.baselineprofiledemo.sdk.PayloadEngine

class AdsParser {
    fun parse(payload: String): List<AdsRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            AdsRecord(
                id = row.id,
                name = "ads-" + row.name,
                score = row.score xor 87,
                tags = row.tags + "ads",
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
