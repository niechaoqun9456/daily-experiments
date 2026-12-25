package com.example.baselineprofiledemo.sdk.auth

data class AuthRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
