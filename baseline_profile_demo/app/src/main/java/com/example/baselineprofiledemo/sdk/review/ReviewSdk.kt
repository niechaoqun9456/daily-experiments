package com.example.baselineprofiledemo.sdk.review

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class ReviewSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = ReviewConfig(
            moduleName = "review",
            endpoint = "https://example.invalid/review",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = ReviewParser()
        val cache = ReviewCache()
        val hasher = ReviewHasher()
        val index = ReviewIndex()
        val validator = ReviewValidator()
        val worker = ReviewWorker()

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
