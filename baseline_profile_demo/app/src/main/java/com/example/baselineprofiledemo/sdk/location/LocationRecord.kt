package com.example.baselineprofiledemo.sdk.location

data class LocationRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
