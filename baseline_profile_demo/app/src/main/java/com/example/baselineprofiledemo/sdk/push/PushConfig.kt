package com.example.baselineprofiledemo.sdk.push

data class PushConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
