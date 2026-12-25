package com.example.baselineprofiledemo.sdk.sync

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class SyncSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = SyncConfig(
            moduleName = "sync",
            endpoint = "https://example.invalid/sync",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = SyncParser()
        val cache = SyncCache()
        val hasher = SyncHasher()
        val index = SyncIndex()
        val validator = SyncValidator()
        val worker = SyncWorker()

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
