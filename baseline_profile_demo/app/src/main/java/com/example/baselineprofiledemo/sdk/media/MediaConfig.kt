package com.example.baselineprofiledemo.sdk.media

data class MediaConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
