package com.example.baselineprofiledemo.sdk.update

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class UpdateSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = UpdateConfig(
            moduleName = "update",
            endpoint = "https://example.invalid/update",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = UpdateParser()
        val cache = UpdateCache()
        val hasher = UpdateHasher()
        val index = UpdateIndex()
        val validator = UpdateValidator()
        val worker = UpdateWorker()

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
