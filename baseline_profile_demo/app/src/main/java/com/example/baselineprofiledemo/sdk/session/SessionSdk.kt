package com.example.baselineprofiledemo.sdk.session

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class SessionSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = SessionConfig(
            moduleName = "session",
            endpoint = "https://example.invalid/session",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = SessionParser()
        val cache = SessionCache()
        val hasher = SessionHasher()
        val index = SessionIndex()
        val validator = SessionValidator()
        val worker = SessionWorker()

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
