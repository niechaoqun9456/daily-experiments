package com.example.baselineprofiledemo.sdk.image

data class ImageRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
