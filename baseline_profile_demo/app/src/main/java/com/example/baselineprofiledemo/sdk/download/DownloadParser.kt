package com.example.baselineprofiledemo.sdk.download

import com.example.baselineprofiledemo.sdk.PayloadEngine

class DownloadParser {
    fun parse(payload: String): List<DownloadRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            DownloadRecord(
                id = row.id,
                name = "download-" + row.name,
                score = row.score xor 80,
                tags = row.tags + "download",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 80
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 80)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
