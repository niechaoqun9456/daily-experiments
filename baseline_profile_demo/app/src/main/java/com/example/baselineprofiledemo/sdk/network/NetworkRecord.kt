package com.example.baselineprofiledemo.sdk.network

data class NetworkRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
