package com.example.baselineprofiledemo.sdk.badge

data class BadgeConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
