package com.example.baselineprofiledemo.sdk.wallet

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class WalletSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = WalletConfig(
            moduleName = "wallet",
            endpoint = "https://example.invalid/wallet",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = WalletParser()
        val cache = WalletCache()
        val hasher = WalletHasher()
        val index = WalletIndex()
        val validator = WalletValidator()
        val worker = WalletWorker()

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
