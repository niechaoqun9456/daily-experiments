package com.example.baselineprofiledemo.sdk.notify

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class NotifySdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = NotifyConfig(
            moduleName = "notify",
            endpoint = "https://example.invalid/notify",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = NotifyParser()
        val cache = NotifyCache()
        val hasher = NotifyHasher()
        val index = NotifyIndex()
        val validator = NotifyValidator()
        val worker = NotifyWorker()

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
