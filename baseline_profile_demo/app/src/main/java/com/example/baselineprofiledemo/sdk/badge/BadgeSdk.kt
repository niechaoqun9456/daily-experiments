package com.example.baselineprofiledemo.sdk.badge

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class BadgeSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = BadgeConfig(
            moduleName = "badge",
            endpoint = "https://example.invalid/badge",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = BadgeParser()
        val cache = BadgeCache()
        val hasher = BadgeHasher()
        val index = BadgeIndex()
        val validator = BadgeValidator()
        val worker = BadgeWorker()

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
