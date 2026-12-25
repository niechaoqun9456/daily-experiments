package com.example.baselineprofiledemo.sdk.wallet

class WalletWorker {
    fun run(records: List<WalletRecord>, rounds: Int): Long {
        val codec = WalletCodec()
        val registry = WalletRegistry()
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
        var acc = seed.toLong() * 31L + 10
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i.toLong() + 10)
            acc *= -0x61c8864680b583ebL
            acc = acc xor (acc ushr 29)
        }
        return acc
    }
}
