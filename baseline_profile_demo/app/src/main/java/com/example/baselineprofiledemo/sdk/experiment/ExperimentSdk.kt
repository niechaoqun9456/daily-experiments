package com.example.baselineprofiledemo.sdk.experiment

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class ExperimentSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = ExperimentConfig(
            moduleName = "experiment",
            endpoint = "https://example.invalid/experiment",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = ExperimentParser()
        val cache = ExperimentCache()
        val hasher = ExperimentHasher()
        val index = ExperimentIndex()
        val validator = ExperimentValidator()
        val worker = ExperimentWorker()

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
