package com.example.baselineprofiledemo.sdk.auth

data class AuthConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
