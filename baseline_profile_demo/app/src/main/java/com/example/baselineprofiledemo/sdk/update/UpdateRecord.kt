package com.example.baselineprofiledemo.sdk.update

data class UpdateRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
