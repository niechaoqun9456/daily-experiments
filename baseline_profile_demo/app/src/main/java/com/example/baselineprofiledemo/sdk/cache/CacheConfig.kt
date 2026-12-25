package com.example.baselineprofiledemo.sdk.cache

data class CacheConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
