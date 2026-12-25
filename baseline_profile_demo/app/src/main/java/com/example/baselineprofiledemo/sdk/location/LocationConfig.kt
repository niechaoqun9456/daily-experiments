package com.example.baselineprofiledemo.sdk.location

data class LocationConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
