package com.example.baselineprofiledemo.sdk.payment

data class PaymentConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
