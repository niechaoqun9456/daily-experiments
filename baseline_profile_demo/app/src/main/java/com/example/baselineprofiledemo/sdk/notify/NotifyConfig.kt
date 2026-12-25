package com.example.baselineprofiledemo.sdk.notify

data class NotifyConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
