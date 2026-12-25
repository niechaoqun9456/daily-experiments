package com.example.baselineprofiledemo.sdk.sync

class SyncHasher {
    fun checksum(records: List<SyncRecord>, rounds: Int): Long {
        var acc = 5846L
        acc = acc xor uniqueMix(records.size + rounds)
        records.take(8).forEach { record ->
            acc = acc xor record.score.toLong() xor record.id.toLong()
        }
        return acc
    }

    fun uniqueMix(seed: Int): Long {
        var acc = seed.toLong() xor 5846L
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i.toLong() * 31L + 93)
            acc *= 0x100000001B3L
            acc = acc xor (acc ushr 33)
        }
        return acc
    }
}
