package com.example.baselineprofiledemo.sdk.push

data class PushRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
