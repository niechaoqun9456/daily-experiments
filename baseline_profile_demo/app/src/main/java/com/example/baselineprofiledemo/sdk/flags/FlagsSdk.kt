package com.example.baselineprofiledemo.sdk.flags

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class FlagsSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = FlagsConfig(
            moduleName = "flags",
            endpoint = "https://example.invalid/flags",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = FlagsParser()
        val cache = FlagsCache()
        val hasher = FlagsHasher()
        val index = FlagsIndex()
        val validator = FlagsValidator()
        val worker = FlagsWorker()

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
