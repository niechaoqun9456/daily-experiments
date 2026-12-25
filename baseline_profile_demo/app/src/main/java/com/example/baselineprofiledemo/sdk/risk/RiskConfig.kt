package com.example.baselineprofiledemo.sdk.risk

data class RiskConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
