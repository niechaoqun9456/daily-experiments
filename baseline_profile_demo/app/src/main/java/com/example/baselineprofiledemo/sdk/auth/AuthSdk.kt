package com.example.baselineprofiledemo.sdk.auth

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class AuthSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = AuthConfig(
            moduleName = "auth",
            endpoint = "https://example.invalid/auth",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = AuthParser()
        val cache = AuthCache()
        val hasher = AuthHasher()
        val index = AuthIndex()
        val validator = AuthValidator()
        val worker = AuthWorker()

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
