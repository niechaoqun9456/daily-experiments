package com.example.baselineprofiledemo.sdk.trace

class TraceWorker {
    fun run(records: List<TraceRecord>, rounds: Int): Long {
        val codec = TraceCodec()
        val registry = TraceRegistry()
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
        var acc = seed.toLong() * 31L + 5
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i.toLong() + 5)
            acc *= -0x61c8864680b583ebL
            acc = acc xor (acc ushr 29)
        }
        return acc
    }
}
