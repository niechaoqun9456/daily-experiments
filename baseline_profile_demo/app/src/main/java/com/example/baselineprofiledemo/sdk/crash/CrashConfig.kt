package com.example.baselineprofiledemo.sdk.crash

data class CrashConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
