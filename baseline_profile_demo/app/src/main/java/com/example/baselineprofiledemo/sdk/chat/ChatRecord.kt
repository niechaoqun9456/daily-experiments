package com.example.baselineprofiledemo.sdk.chat

data class ChatRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
