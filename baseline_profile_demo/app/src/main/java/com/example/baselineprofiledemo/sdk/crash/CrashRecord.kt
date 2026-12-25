package com.example.baselineprofiledemo.sdk.crash

data class CrashRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
