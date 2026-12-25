package com.example.baselineprofiledemo.sdk.wallet

data class WalletConfig(
    val moduleName: String,
    val endpoint: String,
    val batchSize: Int,
    val enabled: Boolean,
)
