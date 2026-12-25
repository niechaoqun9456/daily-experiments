package com.example.baselineprofiledemo.sdk.update

data class UpdateConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
