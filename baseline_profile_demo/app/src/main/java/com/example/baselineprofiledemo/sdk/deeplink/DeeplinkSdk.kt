package com.example.baselineprofiledemo.sdk.deeplink

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class DeeplinkSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = DeeplinkConfig(
            moduleName = "deeplink",
            endpoint = "https://example.invalid/deeplink",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = DeeplinkParser()
        val cache = DeeplinkCache()
        val hasher = DeeplinkHasher()
        val index = DeeplinkIndex()
        val validator = DeeplinkValidator()
        val worker = DeeplinkWorker()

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
