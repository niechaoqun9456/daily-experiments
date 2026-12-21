package com.example.modularnav.api

import android.content.Context

/**
 * Shared navigation contract. Features depend on this interface only.
 * The implementation lives in :navigation-impl and is the only module that
 * knows the concrete Activity classes.
 */
interface AppNavigator {
    fun openOrderList(from: Context)

    fun openOrderDetail(from: Context, orderId: String)

    fun openUserProfile(from: Context, userId: String)
}
