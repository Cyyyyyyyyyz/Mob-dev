package com.pixelpulse.app

import android.content.Intent
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ShopActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shop)
        installBackButton() // Assuming this is handled via an extension function or base class

        // 1. Find Header Icons (Matching the new XML header)
        val btnProfile = findViewById<ImageView>(R.id.btnProfile)
        val btnCart = findViewById<ImageView>(R.id.btnCart)
        val btnPhone = findViewById<ImageView>(R.id.btnPhone)

        // 2. Find Product Buttons (Matching the new XML cards)
        val btnBuildHeadset = findViewById<Button>(R.id.btnBuildHeadset)
        val btnBuildKeyboard = findViewById<Button>(R.id.btnBuildKeyboard)
        val btnBuildMouse = findViewById<Button>(R.id.btnBuildMouse)

        // 3. Set Header Click Listeners
        btnProfile.setOnClickListener { openScreen(AccountActivity::class.java) }
        btnCart.setOnClickListener { openScreen(CartActivity::class.java) }
        btnPhone.setOnClickListener { openScreen(ContactUsActivity::class.java) }

        // 4. Bind product cards
        bindProduct(R.id.cardStarryNight, "starry-night")
        bindProduct(R.id.cardWeepingWoman, "weeping-woman")
        bindProduct(R.id.cardHeadset, "gaming-headset")
        bindProduct(R.id.cardKeyboard, "mechanical-keyboard")
        bindProduct(R.id.cardMouse, "gaming-mice")

        // 5. Set product button click listeners
        btnBuildHeadset.setOnClickListener { addToCart("gaming-headset") }
        btnBuildKeyboard.setOnClickListener { addToCart("mechanical-keyboard") }
        btnBuildMouse.setOnClickListener { addToCart("gaming-mice") }
    }

    private fun bindProduct(viewId: Int, productId: String) {
        findViewById<View>(viewId)?.apply {
            isClickable = true
            isFocusable = true
            setOnTouchListener { view, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> view.animate().scaleX(0.985f).scaleY(0.985f).setDuration(90).start()
                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> view.animate().scaleX(1f).scaleY(1f).setDuration(120).start()
                }
                false
            }
            setOnClickListener { openProduct(productId) }
        }
    }

    private fun openProduct(productId: String) {
        val intent = Intent(this, ProductDetailActivity::class.java)
            .putExtra(ProductDetailActivity.EXTRA_PRODUCT_ID, productId)
        startActivity(intent)
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }

    private fun addToCart(productId: String) {
        val product = ProductRepository.requireProduct(productId)
        CartStore.add(this, productId)
        Toast.makeText(this, "${product.name} added to cart", Toast.LENGTH_SHORT).show()
        openScreen(CartActivity::class.java)
    }

    private fun openScreen(screen: Class<*>) {
        startActivity(Intent(this, screen))
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }
}
