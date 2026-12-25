package com.example.baselineprofiledemo.sdk.wallet

import com.example.baselineprofiledemo.sdk.PayloadEngine

class WalletParser {
    fun parse(payload: String): List<WalletRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            WalletRecord(
                id = row.id,
                name = "wallet-" + row.name,
                score = row.score xor 10,
                tags = row.tags + "wallet",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 10
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 10)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
