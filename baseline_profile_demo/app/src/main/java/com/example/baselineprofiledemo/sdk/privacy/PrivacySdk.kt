package com.example.baselineprofiledemo.sdk.privacy

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class PrivacySdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = PrivacyConfig(
            moduleName = "privacy",
            endpoint = "https://example.invalid/privacy",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = PrivacyParser()
        val cache = PrivacyCache()
        val hasher = PrivacyHasher()
        val index = PrivacyIndex()
        val validator = PrivacyValidator()
        val worker = PrivacyWorker()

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
