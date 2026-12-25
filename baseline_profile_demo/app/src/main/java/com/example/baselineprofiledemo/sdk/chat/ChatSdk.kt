package com.example.baselineprofiledemo.sdk.chat

import com.example.baselineprofiledemo.sdk.ModuleResult
import com.example.baselineprofiledemo.sdk.StartupWorkConfig

class ChatSdk {
    fun init(sharedPayload: String): ModuleResult {
        val config = ChatConfig(
            moduleName = "chat",
            endpoint = "https://example.invalid/chat",
            batchSize = StartupWorkConfig.PAYLOAD_ITEMS,
            enabled = true,
        )
        val parser = ChatParser()
        val cache = ChatCache()
        val hasher = ChatHasher()
        val index = ChatIndex()
        val validator = ChatValidator()
        val worker = ChatWorker()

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
