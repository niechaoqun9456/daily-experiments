package com.example.baselineprofiledemo.sdk.feed

data class FeedRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
