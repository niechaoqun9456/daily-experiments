package com.example.baselineprofiledemo.sdk.trace

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class TraceSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = TraceConfig(
            moduleName = "trace",
            endpoint = "https://example.invalid/trace",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = TraceParser()
        val cache = TraceCache()
        val hasher = TraceHasher()
        val index = TraceIndex()
        val validator = TraceValidator()
        val worker = TraceWorker()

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
