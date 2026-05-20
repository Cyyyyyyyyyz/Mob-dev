package com.pixelpulse.app

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.MotionEvent
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class ContactUsActivity : AppCompatActivity() {

    private lateinit var mapWebView: WebView

    @SuppressLint("SetJavaScriptEnabled", "ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact_us)
        installBackButton()

        bindOptionalClick(R.id.btnShop) { openScreen(ShopActivity::class.java, finishCurrent = true) }
        bindOptionalClick(R.id.btnCollections) { openScreen(CollectionsActivity::class.java) }
        bindOptionalClick(R.id.btnBrand) { openScreen(BrandActivity::class.java) }
        bindOptionalClick(R.id.btnProfile) { openScreen(AccountActivity::class.java) }
        bindOptionalClick(R.id.btnCart) { openScreen(CartActivity::class.java) }
        bindOptionalClick(R.id.btnPhone) { }

        mapWebView = findViewById(R.id.mapWebView)
        mapWebView.webViewClient = WebViewClient()
        mapWebView.webChromeClient = WebChromeClient()
        mapWebView.settings.javaScriptEnabled = true
        mapWebView.settings.setSupportZoom(true)
        mapWebView.settings.builtInZoomControls = true
        mapWebView.settings.displayZoomControls = false
        mapWebView.settings.domStorageEnabled = true
        mapWebView.settings.loadWithOverviewMode = true
        mapWebView.settings.useWideViewPort = true
        mapWebView.setOnTouchListener { view, event ->
            view.parent.requestDisallowInterceptTouchEvent(true)
            if (event.action == MotionEvent.ACTION_UP || event.action == MotionEvent.ACTION_CANCEL) {
                view.parent.requestDisallowInterceptTouchEvent(false)
            }
            false
        }

        mapWebView.loadDataWithBaseURL(
            "https://www.google.com",
            mapHtml,
            "text/html",
            "UTF-8",
            null
        )
    }

    private fun openScreen(screen: Class<*>, finishCurrent: Boolean = false) {
        startActivity(Intent(this, screen))
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        if (finishCurrent) finish()
    }

    override fun onResume() {
        super.onResume()
        if (::mapWebView.isInitialized) mapWebView.onResume()
    }

    override fun onPause() {
        if (::mapWebView.isInitialized) mapWebView.onPause()
        super.onPause()
    }

    override fun onDestroy() {
        if (::mapWebView.isInitialized) {
            mapWebView.stopLoading()
            mapWebView.webChromeClient = null
            mapWebView.webViewClient = android.webkit.WebViewClient()
            mapWebView.destroy()
        }
        super.onDestroy()
    }

    private val mapHtml = """
        <!doctype html>
        <html>
        <head>
            <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=5.0">
            <style>
                html, body, iframe {
                    width: 100%;
                    height: 100%;
                    margin: 0;
                    padding: 0;
                    border: 0;
                    overflow: hidden;
                    background: #d7d7d7;
                }
            </style>
        </head>
        <body>
            <iframe
                src="https://www.google.com/maps/embed?pb=!1m18!1m12!1m3!1d4126.203139382745!2d139.67107197641647!3d35.28462655165772!2m3!1f0!2f0!3f0!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x601841f56b8599fd%3A0x4a7be5b563be7d0e!2sAnd%20shop!5e1!3m2!1sen!2sph!4v1778674794831!5m2!1sen!2sph"
                allowfullscreen=""
                loading="lazy"
                referrerpolicy="no-referrer-when-downgrade">
            </iframe>
        </body>
        </html>
    """.trimIndent()
}
