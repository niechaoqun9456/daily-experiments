package com.example.modularnav.featureb

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FeatureBActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feature_b)

        val orderId = intent.getStringExtra(EXTRA_ORDER_ID).orEmpty()
        findViewById<TextView>(R.id.orderId).text = "订单号  $orderId"
        findViewById<TextView>(R.id.moduleHint).text =
            "这个页面属于 :feature_b。Feature A 没有引用这个 Activity，跳转是 :app 在回调里完成的。"

        findViewById<Button>(R.id.backButton).setOnClickListener {
            finish()
        }
    }

    companion object {
        const val EXTRA_ORDER_ID = "order_id"

        fun intent(context: Context, orderId: String): Intent {
            return Intent(context, FeatureBActivity::class.java)
                .putExtra(EXTRA_ORDER_ID, orderId)
        }
    }
}
