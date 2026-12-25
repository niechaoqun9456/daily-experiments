package com.example.baselineprofiledemo.sdk.device

data class DeviceConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
