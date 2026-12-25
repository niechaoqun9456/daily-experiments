package com.example.baselineprofiledemo.sdk.download

data class DownloadRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
