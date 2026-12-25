package com.example.baselineprofiledemo.sdk.deeplink

data class DeeplinkRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
