package com.example.baselineprofiledemo.sdk.location

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class LocationSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = LocationConfig(
            moduleName = "location",
            endpoint = "https://example.invalid/location",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = LocationParser()
        val cache = LocationCache()
        val hasher = LocationHasher()
        val index = LocationIndex()
        val validator = LocationValidator()
        val worker = LocationWorker()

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
