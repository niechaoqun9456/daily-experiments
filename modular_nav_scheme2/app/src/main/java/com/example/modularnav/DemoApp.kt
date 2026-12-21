package com.example.modularnav

import android.app.Application
import com.example.modularnav.api.AppNavigator
import com.example.modularnav.api.NavigatorProvider
import com.example.modularnav.impl.NavigationGraph

class DemoApp : Application(), NavigatorProvider {
    override lateinit var appNavigator: AppNavigator
        private set

    override fun onCreate() {
        super.onCreate()
        appNavigator = NavigationGraph.createNavigator()
    }
}
