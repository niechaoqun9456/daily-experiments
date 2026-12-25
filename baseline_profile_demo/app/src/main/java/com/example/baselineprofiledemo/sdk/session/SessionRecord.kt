package com.example.baselineprofiledemo.sdk.session

data class SessionRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
