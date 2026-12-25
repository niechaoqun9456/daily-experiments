package com.example.baselineprofiledemo.sdk.feed

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class FeedSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = FeedConfig(
            moduleName = "feed",
            endpoint = "https://example.invalid/feed",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = FeedParser()
        val cache = FeedCache()
        val hasher = FeedHasher()
        val index = FeedIndex()
        val validator = FeedValidator()
        val worker = FeedWorker()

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
