package com.pixelpulse.app

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var product: Product
    private lateinit var productImage: ImageView
    private var imageIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)
        installBackButton()

        product = ProductRepository.requireProduct(intent.getStringExtra(EXTRA_PRODUCT_ID))
        productImage = findViewById(R.id.imgProduct)

        findViewById<TextView>(R.id.txtEditionTitle).text = product.category
        findViewById<TextView>(R.id.txtProductName).text = product.name.uppercase()
        findViewById<TextView>(R.id.txtProductPrice).text = product.price
        findViewById<TextView>(R.id.txtProductDescription).text = product.description

        bindHeaderNavigation()
        bindCarousel()
        bindAddToCart()
        updateImage(animate = false)
    }

    private fun bindHeaderNavigation() {
        bindOptionalClick(R.id.btnShop) { openScreen(ShopActivity::class.java) }
        bindOptionalClick(R.id.btnCollections) { openScreen(CollectionsActivity::class.java) }
        bindOptionalClick(R.id.btnBrand) { openScreen(BrandActivity::class.java) }
        bindOptionalClick(R.id.btnProfile) { openScreen(AccountActivity::class.java) }
        bindOptionalClick(R.id.btnCart) { openScreen(CartActivity::class.java) }
        bindOptionalClick(R.id.btnPhone) { openScreen(ContactUsActivity::class.java) }
    }

    private fun bindCarousel() {
        findViewById<ImageButton>(R.id.btnPreviousImage).setOnClickListener {
            imageIndex = if (imageIndex == 0) product.images.lastIndex else imageIndex - 1
            updateImage()
        }
        findViewById<ImageButton>(R.id.btnNextImage).setOnClickListener {
            imageIndex = if (imageIndex == product.images.lastIndex) 0 else imageIndex + 1
            updateImage()
        }
    }

    private fun updateImage(animate: Boolean = true) {
        if (!animate) {
            productImage.setImageResource(product.images[imageIndex])
            return
        }
        productImage.animate().alpha(0f).setDuration(110).withEndAction {
            productImage.setImageResource(product.images[imageIndex])
            productImage.animate().alpha(1f).setDuration(140).start()
        }.start()
    }

    private fun bindAddToCart() {
        findViewById<TextView>(R.id.btnAddToCart).setOnClickListener {
            CartStore.add(this, product.id)
            Toast.makeText(this, "${product.name} added to cart", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openScreen(screen: Class<*>) {
        startActivity(Intent(this, screen))
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }

    companion object {
        const val EXTRA_PRODUCT_ID = "extra_product_id"
    }
}
