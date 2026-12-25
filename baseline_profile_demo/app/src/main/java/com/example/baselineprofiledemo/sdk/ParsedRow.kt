package com.example.baselineprofiledemo.sdk

data class ParsedRow(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
