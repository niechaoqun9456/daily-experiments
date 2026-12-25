package com.example.baselineprofiledemo.sdk.network

class NetworkCodec {
    fun encode(records: List<NetworkRecord>): String {
        val builder = StringBuilder(records.size * 24)
        records.forEach { record ->
            builder.append(record.id).append(':').append(record.name)
            builder.append(':').append(record.score).append('|')
        }
        return builder.toString()
    }

    fun fingerprint(encoded: String): Int {
        var hash = 28
        encoded.forEach { ch ->
            hash = hash * 31 + ch.code
        }
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            hash = hash xor (i * 17 + 28)
            hash = hash * 1103515245 + 12345
        }
        return hash
    }
}
