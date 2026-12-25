package com.example.baselineprofiledemo.sdk.privacy

data class PrivacyRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
