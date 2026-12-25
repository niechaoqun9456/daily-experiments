package com.example.baselineprofiledemo.sdk.sync

data class SyncConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
