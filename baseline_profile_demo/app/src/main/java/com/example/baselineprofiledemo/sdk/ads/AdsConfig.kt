package com.example.baselineprofiledemo.sdk.ads

data class AdsConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
