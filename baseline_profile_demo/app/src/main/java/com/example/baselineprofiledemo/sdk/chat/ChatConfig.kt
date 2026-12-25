package com.example.baselineprofiledemo.sdk.chat

data class ChatConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
