package com.example.baselineprofiledemo.sdk.metrics

data class MetricsRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
