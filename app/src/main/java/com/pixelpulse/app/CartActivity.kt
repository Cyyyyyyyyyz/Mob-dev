package com.pixelpulse.app

import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class CartActivity : AppCompatActivity() {

    private data class CartLine(
        val productId: String,
        val rowId: Int,
        val bagId: Int,
        val minusId: Int,
        val quantityId: Int,
        val plusId: Int,
        val unitPrice: Double,
        var quantity: Int = 0,
        var selected: Boolean = false
    )

    private lateinit var lines: List<CartLine>
    private lateinit var txtCartCountPill: TextView
    private lateinit var txtCartTotal: TextView
    private lateinit var btnCheckout: TextView
    private lateinit var bagSelectAll: ImageView
    private lateinit var bagGalleryAll: ImageView
    private lateinit var bagGamingAll: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chart)
        installBackButton()

        bindHeaderNavigation()
        bindCartState()
        bindProductNavigation()
        updateCartUi()
    }

    private fun bindHeaderNavigation() {
        bindOptionalClick(R.id.btnShop) { openScreen(ShopActivity::class.java, finishCurrent = true) }
        bindOptionalClick(R.id.btnCollections) { openScreen(CollectionsActivity::class.java) }
        bindOptionalClick(R.id.btnBrand) { openScreen(BrandActivity::class.java) }
        bindOptionalClick(R.id.btnProfile) { openScreen(AccountActivity::class.java) }
        bindOptionalClick(R.id.btnPhone) { openScreen(ContactUsActivity::class.java) }
    }

    private fun bindCartState() {
        txtCartCountPill = findViewById(R.id.txtCartCountPill)
        txtCartTotal = findViewById(R.id.txtCartTotal)
        btnCheckout = findViewById(R.id.btnCheckout)
        bagSelectAll = findViewById(R.id.bagSelectAll)
        bagGalleryAll = findViewById(R.id.bagGalleryAll)
        bagGamingAll = findViewById(R.id.bagGamingAll)

        lines = listOf(
            CartLine("water-lilies", R.id.cardWaterLilies, R.id.bagWaterLilies, R.id.btnMinusWaterLilies, R.id.txtQtyWaterLilies, R.id.btnPlusWaterLilies, 350.67),
            CartLine("weeping-woman", R.id.cardWeepingWoman, R.id.bagWeepingWoman, R.id.btnMinusWeepingWoman, R.id.txtQtyWeepingWoman, R.id.btnPlusWeepingWoman, 350.67),
            CartLine("starry-night", R.id.cardStarryNight, R.id.bagStarryNight, R.id.btnMinusStarryNight, R.id.txtQtyStarryNight, R.id.btnPlusStarryNight, 350.67),
            CartLine("gaming-headset", R.id.cardHeadset, R.id.bagHeadset, R.id.btnMinusHeadset, R.id.txtQtyHeadset, R.id.btnPlusHeadset, 2299.00),
            CartLine("mechanical-keyboard", R.id.cardKeyboard, R.id.bagKeyboard, R.id.btnMinusKeyboard, R.id.txtQtyKeyboard, R.id.btnPlusKeyboard, 4500.00),
            CartLine("gaming-mice", R.id.cardMouse, R.id.bagMouse, R.id.btnMinusMouse, R.id.txtQtyMouse, R.id.btnPlusMouse, 3800.00)
        )
        lines.forEach { line ->
            line.quantity = CartStore.getQuantity(this, line.productId)
            line.selected = line.quantity > 0
        }

        lines.forEach { line ->
            findViewById<ImageView>(line.bagId).setOnClickListener {
                line.selected = !line.selected
                updateCartUi()
            }
            findViewById<ImageButton>(line.minusId).setOnClickListener {
                if (line.quantity > 0) line.quantity--
                CartStore.setQuantity(this, line.productId, line.quantity)
                updateCartUi()
            }
            findViewById<ImageButton>(line.plusId).setOnClickListener {
                line.quantity++
                if (!line.selected) line.selected = true
                CartStore.setQuantity(this, line.productId, line.quantity)
                updateCartUi()
            }
        }

        bagSelectAll.setOnClickListener { toggleAll() }
        bagGalleryAll.setOnClickListener { toggleGroup(setOf("water-lilies", "weeping-woman", "starry-night")) }
        bagGamingAll.setOnClickListener { toggleGroup(setOf("gaming-headset", "mechanical-keyboard", "gaming-mice")) }
        findViewById<TextView>(R.id.txtSelectAll).setOnClickListener { toggleAll() }
        btnCheckout.setOnClickListener { checkoutSelectedItems() }
    }

    private fun bindProductNavigation() {
        lines.forEach { line ->
            findViewById<View>(line.rowId).apply {
                setOnTouchListener { view, event ->
                    when (event.action) {
                        MotionEvent.ACTION_DOWN -> view.animate().scaleX(0.985f).scaleY(0.985f).setDuration(90).start()
                        MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> view.animate().scaleX(1f).scaleY(1f).setDuration(120).start()
                    }
                    false
                }
                setOnClickListener { openProduct(line.productId) }
            }
        }
    }

    private fun toggleAll() {
        val shouldSelect = lines.any { !it.selected }
        lines.forEach { it.selected = shouldSelect }
        updateCartUi()
    }

    private fun toggleGroup(ids: Set<String>) {
        val group = lines.filter { it.productId in ids }
        val shouldSelect = group.any { !it.selected }
        group.forEach { it.selected = shouldSelect }
        updateCartUi()
    }

    private fun updateCartUi() {
        lines.forEach { line ->
            findViewById<TextView>(line.quantityId).text = line.quantity.toString()
            findViewById<ImageView>(line.bagId).setImageResource(if (line.selected) R.drawable.ic_bag_checked else R.drawable.ic_bag_empty)
        }

        val galleryIds = setOf("water-lilies", "weeping-woman", "starry-night")
        val gamingIds = setOf("gaming-headset", "mechanical-keyboard", "gaming-mice")
        val allSelected = lines.all { it.selected }
        val gallerySelected = lines.filter { it.productId in galleryIds }.all { it.selected }
        val gamingSelected = lines.filter { it.productId in gamingIds }.all { it.selected }
        bagSelectAll.setImageResource(if (allSelected) R.drawable.ic_bag_checked else R.drawable.ic_bag_empty)
        bagGalleryAll.setImageResource(if (gallerySelected) R.drawable.ic_bag_checked else R.drawable.ic_bag_empty)
        bagGamingAll.setImageResource(if (gamingSelected) R.drawable.ic_bag_checked else R.drawable.ic_bag_empty)

        val totalQuantity = lines.sumOf { it.quantity }
        val checkoutQuantity = lines.filter { it.selected }.sumOf { it.quantity }
        val total = lines.filter { it.selected }.sumOf { it.quantity * it.unitPrice }

        txtCartCountPill.text = "($totalQuantity item inside the chart)"
        txtCartTotal.text = String.format(Locale.US, "PHP %,.2f", total)
        btnCheckout.text = "CHECK OUT ($checkoutQuantity)"
    }

    private fun checkoutSelectedItems() {
        val selectedLines = lines.filter { it.selected && it.quantity > 0 }
        if (selectedLines.isEmpty()) {
            Toast.makeText(this, "Select an item and quantity first", Toast.LENGTH_SHORT).show()
            return
        }

        val totalQuantity = selectedLines.sumOf { it.quantity }
        val total = selectedLines.sumOf { it.quantity * it.unitPrice }
        showCheckoutDialog(totalQuantity, total) {
            selectedLines.forEach { line ->
                line.quantity = 0
                line.selected = false
                CartStore.setQuantity(this, line.productId, 0)
            }
            updateCartUi()
        }
    }

    private fun showCheckoutDialog(totalQuantity: Int, total: Double, onDone: () -> Unit) {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.dialog_checkout_success)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        dialog.findViewById<TextView>(R.id.txtCheckoutMessage).text = String.format(
            Locale.US,
            "Your order for %d item(s) has been placed.\nTotal: PHP %,.2f",
            totalQuantity,
            total
        )
        dialog.findViewById<TextView>(R.id.btnCheckoutOk).setOnClickListener {
            onDone()
            dialog.dismiss()
        }

        dialog.show()
        dialog.window?.setLayout(
            (resources.displayMetrics.widthPixels * 0.86f).toInt(),
            android.view.WindowManager.LayoutParams.WRAP_CONTENT
        )
    }

    private fun openProduct(productId: String) {
        val intent = Intent(this, ProductDetailActivity::class.java)
            .putExtra(ProductDetailActivity.EXTRA_PRODUCT_ID, productId)
        startActivity(intent)
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }

    private fun openScreen(screen: Class<*>, finishCurrent: Boolean = false) {
        startActivity(Intent(this, screen))
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        if (finishCurrent) finish()
    }
}
