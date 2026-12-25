package com.example.baselineprofiledemo.sdk.device

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class DeviceSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = DeviceConfig(
            moduleName = "device",
            endpoint = "https://example.invalid/device",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = DeviceParser()
        val cache = DeviceCache()
        val hasher = DeviceHasher()
        val index = DeviceIndex()
        val validator = DeviceValidator()
        val worker = DeviceWorker()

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
