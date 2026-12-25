package com.example.baselineprofiledemo.sdk.network

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class NetworkSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = NetworkConfig(
            moduleName = "network",
            endpoint = "https://example.invalid/network",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = NetworkParser()
        val cache = NetworkCache()
        val hasher = NetworkHasher()
        val index = NetworkIndex()
        val validator = NetworkValidator()
        val worker = NetworkWorker()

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
