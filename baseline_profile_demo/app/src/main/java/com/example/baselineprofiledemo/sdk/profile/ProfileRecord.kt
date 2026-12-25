package com.example.baselineprofiledemo.sdk.profile

data class ProfileRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
