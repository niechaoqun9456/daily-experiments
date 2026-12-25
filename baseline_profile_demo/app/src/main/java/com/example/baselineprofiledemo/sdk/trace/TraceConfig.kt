package com.example.baselineprofiledemo.sdk.trace

data class TraceConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
