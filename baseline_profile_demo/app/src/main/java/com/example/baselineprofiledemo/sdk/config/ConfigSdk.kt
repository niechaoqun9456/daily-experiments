package com.example.baselineprofiledemo.sdk.config

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class ConfigSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = ConfigConfig(
            moduleName = "config",
            endpoint = "https://example.invalid/config",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = ConfigParser()
        val cache = ConfigCache()
        val hasher = ConfigHasher()
        val index = ConfigIndex()
        val validator = ConfigValidator()
        val worker = ConfigWorker()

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
