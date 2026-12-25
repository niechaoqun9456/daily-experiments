package com.example.baselineprofiledemo.sdk.experiment

data class ExperimentRecord(
    val id: Int,
    val name: String,
    val score: Int,
    val tags: List<String>,
)
