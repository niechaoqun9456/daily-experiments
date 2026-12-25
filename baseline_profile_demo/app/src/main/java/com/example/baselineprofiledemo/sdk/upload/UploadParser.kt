package com.example.baselineprofiledemo.sdk.upload

import com.example.baselineprofiledemo.sdk.PayloadEngine

class UploadParser {
    fun parse(payload: String): List<UploadRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            UploadRecord(
                id = row.id,
                name = "upload-" + row.name,
                score = row.score xor 70,
                tags = row.tags + "upload",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 70
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 70)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
