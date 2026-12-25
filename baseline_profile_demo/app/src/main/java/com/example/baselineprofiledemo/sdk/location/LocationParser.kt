package com.example.baselineprofiledemo.sdk.location

import com.example.baselineprofiledemo.sdk.PayloadEngine

class LocationParser {
    fun parse(payload: String): List<LocationRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            LocationRecord(
                id = row.id,
                name = "location-" + row.name,
                score = row.score xor 81,
                tags = row.tags + "location",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 81
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 81)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
