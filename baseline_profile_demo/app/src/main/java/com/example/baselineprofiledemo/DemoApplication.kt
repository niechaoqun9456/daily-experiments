package com.example.baselineprofiledemo

import android.app.Application
import com.example.baselineprofiledemo.sdk.FakeSdkBootstrap

class DemoApplication : Application() {
    override fun onCreate() {
        StartupTrace.markAppOnCreateStart()
        super.onCreate()
        FakeSdkBootstrap.initializeAll(this)
        StartupTrace.markAppOnCreateEnd()
    }
}
