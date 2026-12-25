package com.example.baselineprofiledemo.sdk.search

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class SearchSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = SearchConfig(
            moduleName = "search",
            endpoint = "https://example.invalid/search",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = SearchParser()
        val cache = SearchCache()
        val hasher = SearchHasher()
        val index = SearchIndex()
        val validator = SearchValidator()
        val worker = SearchWorker()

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
