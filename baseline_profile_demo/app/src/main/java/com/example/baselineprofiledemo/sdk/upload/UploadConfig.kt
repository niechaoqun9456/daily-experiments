package com.example.baselineprofiledemo.sdk.upload

data class UploadConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
