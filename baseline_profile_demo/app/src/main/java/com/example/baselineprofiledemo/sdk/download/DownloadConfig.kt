package com.example.baselineprofiledemo.sdk.download

data class DownloadConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
