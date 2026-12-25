package com.example.baselineprofiledemo.sdk.payment

import com.example.baselineprofiledemo.sdk.PayloadEngine

class PaymentParser {
    fun parse(payload: String): List<PaymentRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            PaymentRecord(
                id = row.id,
                name = "payment-" + row.name,
                score = row.score xor 7,
                tags = row.tags + "payment",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 7
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 7)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
