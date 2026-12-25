package com.example.baselineprofiledemo.sdk.flags

data class FlagsConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
