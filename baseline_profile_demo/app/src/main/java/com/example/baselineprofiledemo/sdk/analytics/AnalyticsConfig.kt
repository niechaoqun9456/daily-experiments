package com.example.baselineprofiledemo.sdk.analytics

data class AnalyticsConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
