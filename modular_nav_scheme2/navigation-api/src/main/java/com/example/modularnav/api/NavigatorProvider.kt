package com.example.modularnav.api

import android.content.Context

interface NavigatorProvider {
    val appNavigator: AppNavigator
}

fun Context.appNavigator(): AppNavigator {
    val app = applicationContext
    check(app is NavigatorProvider) {
        "Application must implement NavigatorProvider"
    }
    return app.appNavigator
}
