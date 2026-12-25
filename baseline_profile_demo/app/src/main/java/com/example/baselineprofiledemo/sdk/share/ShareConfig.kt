package com.example.baselineprofiledemo.sdk.share

data class ShareConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
