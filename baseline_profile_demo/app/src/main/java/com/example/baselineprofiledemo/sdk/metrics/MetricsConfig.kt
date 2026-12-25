package com.example.baselineprofiledemo.sdk.metrics

data class MetricsConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
