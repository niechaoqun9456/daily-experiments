package com.example.baselineprofiledemo.sdk

/**
 * Tuned so interpreted cold start is heavy enough for a Baseline Profile
 * speed-profile compile to show a measurable drop, without looking like a hang.
 */
object StartupWorkConfig {
    const val PAYLOAD_ITEMS = 160
    const val HASH_ROUNDS = 4
    const val MIX_ITERS = 90_000
    const val CARD_COUNT = 18
}
