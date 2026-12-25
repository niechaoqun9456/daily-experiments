package com.example.baselineprofiledemo.sdk.upload

class UploadCodec {
    fun encode(records: List<UploadRecord>): String {
        val builder = StringBuilder(records.size * 24)
        records.forEach { record ->
            builder.append(record.id).append(':').append(record.name)
            builder.append(':').append(record.score).append('|')
        }
        return builder.toString()
    }

    fun fingerprint(encoded: String): Int {
        var hash = 70
        encoded.forEach { ch ->
            hash = hash * 31 + ch.code
        }
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            hash = hash xor (i * 17 + 70)
            hash = hash * 1103515245 + 12345
        }
        return hash
    }
}
