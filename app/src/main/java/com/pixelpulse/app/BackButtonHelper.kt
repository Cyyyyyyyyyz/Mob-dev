package com.pixelpulse.app

import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

fun AppCompatActivity.installBackButton() {
    findViewById<View?>(R.id.btnBack)?.let { backButton ->
        backButton.setOnClickListener {
            finish()
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
        return
    }

    if (findViewById<View?>(android.R.id.home) != null) return

    val backButton = ImageButton(this).apply {
        id = android.R.id.home
        setImageResource(R.drawable.ic_arrow_left)
        setColorFilter(Color.WHITE)
        background = null
        contentDescription = "Back"
        elevation = 30f
        scaleType = android.widget.ImageView.ScaleType.CENTER
        alpha = 0.92f
        setPadding(dp(5), dp(5), dp(5), dp(5))
        setOnClickListener {
            finish()
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }

    addContentView(
        backButton,
        FrameLayout.LayoutParams(dp(32), dp(32)).apply {
            gravity = Gravity.TOP or Gravity.START
            leftMargin = dp(18)
            topMargin = dp(34)
        }
    )
}

private fun AppCompatActivity.dp(value: Int): Int {
    return (value * resources.displayMetrics.density).toInt()
}

fun AppCompatActivity.bindOptionalClick(viewId: Int, action: () -> Unit) {
    findViewById<View?>(viewId)?.setOnClickListener { action() }
}
