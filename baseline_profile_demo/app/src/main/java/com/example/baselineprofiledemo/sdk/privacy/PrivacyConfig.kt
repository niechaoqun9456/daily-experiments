package com.example.baselineprofiledemo.sdk.privacy

data class PrivacyConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
