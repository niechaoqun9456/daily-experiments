package com.example.modularnav.impl

import com.example.modularnav.api.AppNavigator

object NavigationGraph {
    fun createNavigator(): AppNavigator = AppNavigatorImpl()
}
