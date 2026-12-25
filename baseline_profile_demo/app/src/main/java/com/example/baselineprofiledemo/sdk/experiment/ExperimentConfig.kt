package com.example.baselineprofiledemo.sdk.experiment

data class ExperimentConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
