package com.example.baselineprofiledemo.sdk.trace

data class TraceRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
