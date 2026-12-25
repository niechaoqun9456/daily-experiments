package com.example.baselineprofiledemo.sdk.logging

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class LoggingSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = LoggingConfig(
            moduleName = "logging",
            endpoint = "https://example.invalid/logging",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = LoggingParser()
        val cache = LoggingCache()
        val hasher = LoggingHasher()
        val index = LoggingIndex()
        val validator = LoggingValidator()
        val worker = LoggingWorker()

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
