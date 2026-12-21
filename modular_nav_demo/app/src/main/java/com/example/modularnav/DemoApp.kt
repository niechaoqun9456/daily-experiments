package com.example.modularnav

import android.app.Activity
import android.app.Application
import com.example.modularnav.core.AppNavigator
import com.example.modularnav.featureb.FeatureBActivity

/**
 * :app is the only module that knows both features.
 * Feature A asks to open Feature B; this class performs the actual navigation.
 */
class DemoApp : Application(), AppNavigator {

    override fun openFeatureB(from: Activity, orderId: String) {
        from.startActivity(FeatureBActivity.intent(from, orderId))
    }
}
