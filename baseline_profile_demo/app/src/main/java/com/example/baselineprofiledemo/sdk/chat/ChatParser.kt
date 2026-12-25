package com.example.baselineprofiledemo.sdk.chat

import com.example.baselineprofiledemo.sdk.PayloadEngine

class ChatParser {
    fun parse(payload: String): List<ChatRecord> {
        scramble(payload.length)
        return PayloadEngine.parseRecords(payload).map { row ->
            ChatRecord(
                id = row.id,
                name = "chat-" + row.name,
                score = row.score xor 38,
                tags = row.tags + "chat",
            )
        }
    }

    fun scramble(seed: Int): Int {
        var acc = seed xor 38
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 31 + 38)
            acc = acc * 1664525 + 1013904223
            acc = acc xor (acc ushr 13)
        }
        return acc
    }
}
