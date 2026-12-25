package com.example.baselineprofiledemo.sdk.review

data class ReviewConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
