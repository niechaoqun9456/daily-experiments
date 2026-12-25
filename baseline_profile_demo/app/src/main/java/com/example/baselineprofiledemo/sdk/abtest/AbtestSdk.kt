package com.example.baselineprofiledemo.sdk.abtest

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class AbtestSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = AbtestConfig(
            moduleName = "abtest",
            endpoint = "https://example.invalid/abtest",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = AbtestParser()
        val cache = AbtestCache()
        val hasher = AbtestHasher()
        val index = AbtestIndex()
        val validator = AbtestValidator()
        val worker = AbtestWorker()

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
