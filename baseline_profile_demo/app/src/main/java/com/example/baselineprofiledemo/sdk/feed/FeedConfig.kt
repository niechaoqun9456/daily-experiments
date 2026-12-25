package com.example.baselineprofiledemo.sdk.feed

data class FeedConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
