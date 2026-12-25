package com.example.baselineprofiledemo.sdk.upload

data class UploadRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
