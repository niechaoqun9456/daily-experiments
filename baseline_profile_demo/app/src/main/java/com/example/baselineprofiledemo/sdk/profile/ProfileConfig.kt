package com.example.baselineprofiledemo.sdk.profile

data class ProfileConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
