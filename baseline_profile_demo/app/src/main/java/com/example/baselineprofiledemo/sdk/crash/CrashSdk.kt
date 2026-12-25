package com.example.baselineprofiledemo.sdk.crash

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class CrashSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = CrashConfig(
            moduleName = "crash",
            endpoint = "https://example.invalid/crash",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = CrashParser()
        val cache = CrashCache()
        val hasher = CrashHasher()
        val index = CrashIndex()
        val validator = CrashValidator()
        val worker = CrashWorker()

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
