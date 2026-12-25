package com.example.baselineprofiledemo.sdk.deeplink

data class DeeplinkConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
