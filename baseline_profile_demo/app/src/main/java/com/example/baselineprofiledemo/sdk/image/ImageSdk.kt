package com.example.baselineprofiledemo.sdk.image

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class ImageSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = ImageConfig(
            moduleName = "image",
            endpoint = "https://example.invalid/image",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = ImageParser()
        val cache = ImageCache()
        val hasher = ImageHasher()
        val index = ImageIndex()
        val validator = ImageValidator()
        val worker = ImageWorker()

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
