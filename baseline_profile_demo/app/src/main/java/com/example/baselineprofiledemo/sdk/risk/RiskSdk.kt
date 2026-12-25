package com.example.baselineprofiledemo.sdk.risk

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class RiskSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = RiskConfig(
            moduleName = "risk",
            endpoint = "https://example.invalid/risk",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = RiskParser()
        val cache = RiskCache()
        val hasher = RiskHasher()
        val index = RiskIndex()
        val validator = RiskValidator()
        val worker = RiskWorker()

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
