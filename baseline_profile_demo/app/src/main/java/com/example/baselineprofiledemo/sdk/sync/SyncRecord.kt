package com.example.baselineprofiledemo.sdk.sync

data class SyncRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
