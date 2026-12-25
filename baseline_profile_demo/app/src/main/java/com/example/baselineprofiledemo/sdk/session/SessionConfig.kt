package com.example.baselineprofiledemo.sdk.session

data class SessionConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
