package com.example.baselineprofiledemo.sdk.storage

data class StorageRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
