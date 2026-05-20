package com.pixelpulse.app

import android.content.Context

object CartStore {
    private const val PREFS_NAME = "moment_pulse_cart"

    fun add(context: Context, productId: String, amount: Int = 1) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val nextQuantity = (prefs.getInt(productId, 0) + amount).coerceAtLeast(0)
        prefs.edit().putInt(productId, nextQuantity).apply()
    }

    fun setQuantity(context: Context, productId: String, quantity: Int) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putInt(productId, quantity.coerceAtLeast(0))
            .apply()
    }

    fun getQuantity(context: Context, productId: String): Int {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getInt(productId, 0)
    }
}
