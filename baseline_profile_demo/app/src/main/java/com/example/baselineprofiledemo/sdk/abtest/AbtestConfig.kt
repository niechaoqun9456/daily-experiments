package com.example.baselineprofiledemo.sdk.abtest

data class AbtestConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
