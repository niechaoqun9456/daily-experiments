package com.example.baselineprofiledemo.sdk.media

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class MediaSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = MediaConfig(
            moduleName = "media",
            endpoint = "https://example.invalid/media",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = MediaParser()
        val cache = MediaCache()
        val hasher = MediaHasher()
        val index = MediaIndex()
        val validator = MediaValidator()
        val worker = MediaWorker()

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
