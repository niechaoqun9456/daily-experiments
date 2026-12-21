package com.example.modularnav.order

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.modularnav.api.appNavigator

class OrderListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_list)

        val navigator = appNavigator()
        bindOrderButton(R.id.open_order_1001, "1001", navigator)
        bindOrderButton(R.id.open_order_1002, "1002", navigator)
        bindOrderButton(R.id.open_order_1003, "1003", navigator)

        findViewById<Button>(R.id.open_profile).setOnClickListener {
            navigator.openUserProfile(this, "u-42")
        }
    }

    private fun bindOrderButton(
        buttonId: Int,
        orderId: String,
        navigator: com.example.modularnav.api.AppNavigator,
    ) {
        findViewById<Button>(buttonId).setOnClickListener {
            navigator.openOrderDetail(this, orderId)
        }
    }

    companion object {
        fun intent(context: Context): Intent =
            Intent(context, OrderListActivity::class.java)
    }
}
