package com.example.baselineprofiledemo.sdk.device

import com.example.baselineprofiledemo.sdk.PayloadEngine

class DeviceParser {
    fun parse(payload: String): List<DeviceRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            DeviceRecord(
                id = row.id,
                name = "device-" + row.name,
                score = row.score xor 20,
                tags = row.tags + "device",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 20
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 20)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
