package com.example.baselineprofiledemo.sdk.device

data class DeviceRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
