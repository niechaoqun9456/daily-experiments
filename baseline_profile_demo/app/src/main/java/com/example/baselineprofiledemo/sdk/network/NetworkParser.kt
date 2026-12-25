package com.example.baselineprofiledemo.sdk.network

import com.example.baselineprofiledemo.sdk.PayloadEngine

class NetworkParser {
    fun parse(payload: String): List<NetworkRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            NetworkRecord(
                id = row.id,
                name = "network-" + row.name,
                score = row.score xor 28,
                tags = row.tags + "network",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 28
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 28)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
