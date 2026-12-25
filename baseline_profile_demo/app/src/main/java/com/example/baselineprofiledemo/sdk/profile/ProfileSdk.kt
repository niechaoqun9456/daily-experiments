package com.example.baselineprofiledemo.sdk.profile

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class ProfileSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = ProfileConfig(
            moduleName = "profile",
            endpoint = "https://example.invalid/profile",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = ProfileParser()
        val cache = ProfileCache()
        val hasher = ProfileHasher()
        val index = ProfileIndex()
        val validator = ProfileValidator()
        val worker = ProfileWorker()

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
