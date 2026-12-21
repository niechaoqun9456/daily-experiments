package com.example.modularnav

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.modularnav.api.appNavigator

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        appNavigator().openOrderList(this)
        finish()
    }
}
