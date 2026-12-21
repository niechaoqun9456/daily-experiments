package com.example.modularnav.core

import android.app.Activity

/**
 * Cross-feature navigation contract.
 *
 * Feature modules depend on this interface only. The :app module implements it
 * and starts the destination Activity, so features never depend on each other.
 */
interface AppNavigator {
    fun openFeatureB(from: Activity, orderId: String)
}
