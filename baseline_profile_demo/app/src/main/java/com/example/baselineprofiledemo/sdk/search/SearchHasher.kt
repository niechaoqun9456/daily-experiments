package com.example.baselineprofiledemo.sdk.search

class SearchHasher {
    fun checksum(records: List<SearchRecord>, rounds: Int): Long {
        var acc = 5171L
        acc = acc xor uniqueMix(records.size + rounds)
        records.take(8).forEach { record ->
            acc = acc xor record.score.toLong() xor record.id.toLong()
        }
        return acc
    }

    fun uniqueMix(seed: Int): Long {
        var acc = seed.toLong() xor 5171L
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i.toLong() * 31L + 84)
            acc *= 0x100000001B3L
            acc = acc xor (acc ushr 33)
        }
        return acc
    }
}
