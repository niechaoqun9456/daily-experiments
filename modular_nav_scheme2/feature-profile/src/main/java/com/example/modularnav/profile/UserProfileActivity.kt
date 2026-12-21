package com.example.modularnav.profile

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.modularnav.api.appNavigator

class UserProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_profile)

        val userId = intent.getStringExtra(EXTRA_USER_ID).orEmpty()
        findViewById<TextView>(R.id.profile_user_id).text = "用户 $userId"

        findViewById<Button>(R.id.open_order_from_profile).setOnClickListener {
            appNavigator().openOrderDetail(this, "1001")
        }

        findViewById<Button>(R.id.back_from_profile).setOnClickListener {
            finish()
        }
    }

    companion object {
        const val EXTRA_USER_ID = "user_id"

        fun intent(context: Context, userId: String): Intent =
            Intent(context, UserProfileActivity::class.java)
                .putExtra(EXTRA_USER_ID, userId)
    }
}
