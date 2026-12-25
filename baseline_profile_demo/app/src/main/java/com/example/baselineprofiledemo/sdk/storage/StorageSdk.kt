package com.example.baselineprofiledemo.sdk.storage

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class StorageSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = StorageConfig(
            moduleName = "storage",
            endpoint = "https://example.invalid/storage",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = StorageParser()
        val cache = StorageCache()
        val hasher = StorageHasher()
        val index = StorageIndex()
        val validator = StorageValidator()
        val worker = StorageWorker()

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
