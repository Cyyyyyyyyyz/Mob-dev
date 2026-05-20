package com.pixelpulse.app

import android.content.Intent
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class CollectionsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_collections)
        installBackButton()

        bindOptionalClick(R.id.btnShop) { openScreen(ShopActivity::class.java, finishCurrent = true) }
        bindOptionalClick(R.id.btnProfile) { openScreen(AccountActivity::class.java) }
        bindOptionalClick(R.id.btnCart) { openScreen(CartActivity::class.java) }
        bindOptionalClick(R.id.btnPhone) { openScreen(ContactUsActivity::class.java) }

        bindProduct(R.id.imgStarryNight, "starry-night")
        bindProduct(R.id.imgWaterLilies, "water-lilies")
        bindProduct(R.id.cardWeepingWoman, "weeping-woman")
        bindProduct(R.id.cardHeadset, "gaming-headset")
        bindProduct(R.id.cardKeyboard, "mechanical-keyboard")
        bindProduct(R.id.cardMouse, "gaming-mice")
    }

    private fun bindProduct(viewId: Int, productId: String) {
        findViewById<View>(viewId).apply {
            setOnTouchListener { view, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> view.animate().scaleX(0.985f).scaleY(0.985f).setDuration(90).start()
                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> view.animate().scaleX(1f).scaleY(1f).setDuration(120).start()
                }
                false
            }
            setOnClickListener {
                val intent = Intent(this@CollectionsActivity, ProductDetailActivity::class.java)
                    .putExtra(ProductDetailActivity.EXTRA_PRODUCT_ID, productId)
                startActivity(intent)
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            }
        }
    }

    private fun openScreen(screen: Class<*>, finishCurrent: Boolean = false) {
        startActivity(Intent(this, screen))
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        if (finishCurrent) finish()
    }
}
