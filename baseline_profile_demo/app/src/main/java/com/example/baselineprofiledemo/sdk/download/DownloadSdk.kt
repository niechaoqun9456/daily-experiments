package com.example.baselineprofiledemo.sdk.download

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class DownloadSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = DownloadConfig(
            moduleName = "download",
            endpoint = "https://example.invalid/download",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = DownloadParser()
        val cache = DownloadCache()
        val hasher = DownloadHasher()
        val index = DownloadIndex()
        val validator = DownloadValidator()
        val worker = DownloadWorker()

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
