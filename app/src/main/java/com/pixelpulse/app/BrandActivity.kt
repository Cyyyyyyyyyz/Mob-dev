package com.pixelpulse.app

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class BrandActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_brand)
        installBackButton()

        bindOptionalClick(R.id.btnShop) {
            startActivity(Intent(this, ShopActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            finish()
        }

        bindOptionalClick(R.id.btnCollections) {
            startActivity(Intent(this, CollectionsActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }

        bindOptionalClick(R.id.btnProfile) {
            startActivity(Intent(this, AccountActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }

        bindOptionalClick(R.id.btnCart) {
            startActivity(Intent(this, CartActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }

        bindOptionalClick(R.id.btnPhone) {
            startActivity(Intent(this, ContactUsActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }
}
