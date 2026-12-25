package com.example.baselineprofiledemo.sdk.abtest

data class AbtestRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
