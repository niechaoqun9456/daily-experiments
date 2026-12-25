package com.example.baselineprofiledemo.sdk

/**
 * Shared CPU / allocation / parsing work used by every fake SDK initializer.
 * Baseline Profile can AOT-compile these methods; Thread.sleep would not benefit.
 * mix() stays in Kotlin bytecode on purpose: native SHA-256 would hide AOT gains.
 */
object PayloadEngine {

    fun buildPayload(itemCount: Int): String {
        val builder = StringBuilder(itemCount * 48)
        for (i in 0 until itemCount) {
            if (i > 0) builder.append('\n')
            builder.append("id=").append(i)
            builder.append(";name=item-").append(i)
            builder.append(";score=").append((i * 31 + 7) % 1000)
            builder.append(";tags=core,mod").append(i % 11).append(",bucket").append(i % 5)
        }
        return builder.toString()
    }

    fun parseRecords(payload: String): List<ParsedRow> {
        if (payload.isEmpty()) return emptyList()
        val lines = payload.split('\n')
        val rows = ArrayList<ParsedRow>(lines.size)
        for (line in lines) {
            if (line.isBlank()) continue
            var id = 0
            var name = ""
            var score = 0
            var tags = emptyList<String>()
            val parts = line.split(';')
            for (part in parts) {
                val idx = part.indexOf('=')
                if (idx <= 0) continue
                val key = part.substring(0, idx)
                val value = part.substring(idx + 1)
                when (key) {
                    "id" -> id = value.toInt()
                    "name" -> name = value
                    "score" -> score = value.toInt()
                    "tags" -> tags = value.split(',')
                }
            }
            rows.add(ParsedRow(id = id, name = name, score = score, tags = tags))
        }
        return rows
    }

    fun mix(text: String, salt: Int, rounds: Int): Long {
        var acc = salt.toLong() * -0x61c8864680b583ebL xor text.length.toLong()
        val limit = rounds.coerceAtLeast(1) * 220
        val last = (text.length - 1).coerceAtLeast(0)
        for (i in 0 until limit) {
            val c = if (text.isEmpty()) i else text[i % (last + 1)].code
            acc = acc xor (c.toLong() + i)
            acc *= 0x100000001B3L
            acc = acc xor (acc ushr 33)
            acc *= -0xae502812aa7333L
            acc = acc xor (acc ushr 33)
        }
        return acc
    }
}
