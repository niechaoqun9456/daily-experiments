package com.example.baselineprofiledemo.sdk.network

data class NetworkConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
