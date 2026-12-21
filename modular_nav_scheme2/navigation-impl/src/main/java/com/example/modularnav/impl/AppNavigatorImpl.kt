package com.example.modularnav.impl

import android.content.Context
import com.example.modularnav.api.AppNavigator
import com.example.modularnav.detail.OrderDetailActivity
import com.example.modularnav.order.OrderListActivity
import com.example.modularnav.profile.UserProfileActivity

class AppNavigatorImpl : AppNavigator {
    override fun openOrderList(from: Context) {
        from.startActivity(OrderListActivity.intent(from))
    }

    override fun openOrderDetail(from: Context, orderId: String) {
        from.startActivity(OrderDetailActivity.intent(from, orderId))
    }

    override fun openUserProfile(from: Context, userId: String) {
        from.startActivity(UserProfileActivity.intent(from, userId))
    }
}
