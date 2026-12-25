package com.example.baselineprofiledemo.sdk.push

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class PushSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = PushConfig(
            moduleName = "push",
            endpoint = "https://example.invalid/push",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = PushParser()
        val cache = PushCache()
        val hasher = PushHasher()
        val index = PushIndex()
        val validator = PushValidator()
        val worker = PushWorker()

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
