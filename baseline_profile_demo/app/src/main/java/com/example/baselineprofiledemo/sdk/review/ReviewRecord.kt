package com.example.baselineprofiledemo.sdk.review

data class ReviewRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
