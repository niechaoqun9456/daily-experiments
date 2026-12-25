package com.example.baselineprofiledemo.sdk.storage

data class StorageConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
