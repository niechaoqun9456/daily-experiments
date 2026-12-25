package com.example.baselineprofiledemo.sdk.analytics

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class AnalyticsSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = AnalyticsConfig(
            moduleName = "analytics",
            endpoint = "https://example.invalid/analytics",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = AnalyticsParser()
        val cache = AnalyticsCache()
        val hasher = AnalyticsHasher()
        val index = AnalyticsIndex()
        val validator = AnalyticsValidator()
        val worker = AnalyticsWorker()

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
