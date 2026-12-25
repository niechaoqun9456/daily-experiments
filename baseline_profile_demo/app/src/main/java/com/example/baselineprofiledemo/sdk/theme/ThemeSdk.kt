package com.example.baselineprofiledemo.sdk.theme

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class ThemeSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = ThemeConfig(
            moduleName = "theme",
            endpoint = "https://example.invalid/theme",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = ThemeParser()
        val cache = ThemeCache()
        val hasher = ThemeHasher()
        val index = ThemeIndex()
        val validator = ThemeValidator()
        val worker = ThemeWorker()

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
