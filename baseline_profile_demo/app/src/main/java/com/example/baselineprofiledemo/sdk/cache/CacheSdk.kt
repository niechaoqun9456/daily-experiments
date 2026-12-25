package com.example.baselineprofiledemo.sdk.cache

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class CacheSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = CacheConfig(
            moduleName = "cache",
            endpoint = "https://example.invalid/cache",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = CacheParser()
        val cache = CacheCache()
        val hasher = CacheHasher()
        val index = CacheIndex()
        val validator = CacheValidator()
        val worker = CacheWorker()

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
