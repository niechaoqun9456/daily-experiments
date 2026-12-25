package com.example.baselineprofiledemo.sdk.experiment

class ExperimentValidator {
    fun validate(config: ExperimentConfig, records: List<ExperimentRecord>): Int {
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
        var acc = seed + 44
        repeat(com.example.baselineprofiledemo.sdk.StartupWorkConfig.MIX_ITERS) { i ->
            acc = acc xor (i * 13 + 44)
            acc = acc * 214013 + 2531011
            acc = acc xor (acc ushr 11)
        }
        return acc
    }
}
