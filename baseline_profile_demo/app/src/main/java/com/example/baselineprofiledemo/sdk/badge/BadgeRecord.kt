package com.example.baselineprofiledemo.sdk.badge

data class BadgeRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
