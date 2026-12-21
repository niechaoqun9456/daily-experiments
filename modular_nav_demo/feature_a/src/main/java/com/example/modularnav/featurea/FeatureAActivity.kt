package com.example.modularnav.featurea

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.modularnav.core.AppNavigator

class FeatureAActivity : AppCompatActivity() {

    private val navigator: AppNavigator
        get() = application as AppNavigator

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feature_a)

        findViewById<TextView>(R.id.moduleHint).text =
            "feature_a 看不到 FeatureBActivity。点击订单后，只调用 AppNavigator 回调，由 :app 负责真正跳转。"

        bindOrderButton(R.id.order1001, "1001")
        bindOrderButton(R.id.order1002, "1002")
        bindOrderButton(R.id.order1003, "1003")
    }

    private fun bindOrderButton(buttonId: Int, orderId: String) {
        findViewById<Button>(buttonId).setOnClickListener {
            navigator.openFeatureB(this, orderId)
        }
    }
}
