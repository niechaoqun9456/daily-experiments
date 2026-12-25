package com.example.baselineprofiledemo.sdk.ads

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class AdsSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = AdsConfig(
            moduleName = "ads",
            endpoint = "https://example.invalid/ads",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = AdsParser()
        val cache = AdsCache()
        val hasher = AdsHasher()
        val index = AdsIndex()
        val validator = AdsValidator()
        val worker = AdsWorker()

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
