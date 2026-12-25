package com.example.baselineprofiledemo.sdk.payment

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class PaymentSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = PaymentConfig(
            moduleName = "payment",
            endpoint = "https://example.invalid/payment",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = PaymentParser()
        val cache = PaymentCache()
        val hasher = PaymentHasher()
        val index = PaymentIndex()
        val validator = PaymentValidator()
        val worker = PaymentWorker()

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
