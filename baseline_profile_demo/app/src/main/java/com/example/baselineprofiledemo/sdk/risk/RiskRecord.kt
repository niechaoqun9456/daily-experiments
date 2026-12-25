package com.example.baselineprofiledemo.sdk.risk

data class RiskRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
