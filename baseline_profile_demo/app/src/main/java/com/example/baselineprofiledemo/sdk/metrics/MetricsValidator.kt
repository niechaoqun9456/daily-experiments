package com.example.baselineprofiledemo.sdk.metrics

class MetricsValidator {
    fun validate(config: MetricsConfig, records: List<MetricsRecord>): Int {
        var issues = 0
        if (!config.enabled) issues += 1
        if (config.batchSize <= 0) issues += 2
        records.forEach { record ->
            if (record.name.isBlank()) issues += 1
            if (record.tags.isEmpty()) issues += 1
            if (record.score < 0) issues += 1
        }
        scramble(issues + records.size)
        return issues
    }

    fun scramble(seed: Int): Int {
        var acc = seed + 27
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 13 + 27)
            acc = acc * 214013 + 2531011
            acc = acc xor (acc ushr 11)
        }
        return acc
    }
}
