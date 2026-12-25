package com.example.baselineprofiledemo.sdk.search

data class SearchConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
