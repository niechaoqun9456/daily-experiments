package com.example.baselineprofiledemo.sdk.analytics

data class AnalyticsRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
