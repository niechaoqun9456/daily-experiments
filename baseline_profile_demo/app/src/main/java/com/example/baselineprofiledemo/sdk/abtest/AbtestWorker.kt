package com.example.baselineprofiledemo.sdk.abtest

class AbtestWorker {
    fun run(records: List<AbtestRecord>, rounds: Int): Long {
        val codec = AbtestCodec()
        val registry = AbtestRegistry()
        registry.register(records)
        val encoded = codec.encode(records)
        val fingerprint = codec.fingerprint(encoded)
        val names = registry.sortedNames()
        var acc = fingerprint.toLong() xor registry.size().toLong()
        acc = acc xor uniqueMix(rounds + names.size)
        names.take(12).forEachIndexed { index, value ->
            acc = acc xor value.length.toLong() xor index.toLong()
        }
        return acc
    }

    fun uniqueMix(seed: Int): Long {
        var acc = seed.toLong() * 31L + 75
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i.toLong() + 75)
            acc *= -0x61c8864680b583ebL
            acc = acc xor (acc ushr 29)
        }
        return acc
    }
}
