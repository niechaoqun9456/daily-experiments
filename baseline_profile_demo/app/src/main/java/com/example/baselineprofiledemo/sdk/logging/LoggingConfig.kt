package com.example.baselineprofiledemo.sdk.logging

data class LoggingConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
