package com.example.baselineprofiledemo.sdk.metrics

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class MetricsSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = MetricsConfig(
            moduleName = "metrics",
            endpoint = "https://example.invalid/metrics",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = MetricsParser()
        val cache = MetricsCache()
        val hasher = MetricsHasher()
        val index = MetricsIndex()
        val validator = MetricsValidator()
        val worker = MetricsWorker()

        val records = parser.parse(sharedPayload)
        cache.putAll(records)
        val sorted = cache.snapshotSorted()
        val builtIndex = index.build(sorted)
        val issues = validator.validate(config, sorted)
        val checksum = hasher.checksum(sorted, StartupWorkConfig.HASH_ROUNDS) xor
            worker.run(sorted, StartupWorkConfig.HASH_ROUNDS) xor
            (builtIndex.size + issues).toLong()

        return ModuleResult(
            name = config.moduleName,
            checksum = checksum,
            itemCount = cache.size(),
        )
    }
}
