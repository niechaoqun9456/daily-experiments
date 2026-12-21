package com.example.modularnav.detail

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.modularnav.api.appNavigator

class OrderDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_detail)

        val orderId = intent.getStringExtra(EXTRA_ORDER_ID).orEmpty()
        findViewById<TextView>(R.id.order_detail_id).text = "订单号 $orderId"

        findViewById<Button>(R.id.open_profile_from_detail).setOnClickListener {
            appNavigator().openUserProfile(this, "u-42")
        }

        findViewById<Button>(R.id.back_from_detail).setOnClickListener {
            finish()
        }
    }

    companion object {
        const val EXTRA_ORDER_ID = "order_id"

        fun intent(context: Context, orderId: String): Intent =
            Intent(context, OrderDetailActivity::class.java)
                .putExtra(EXTRA_ORDER_ID, orderId)
    }
}
