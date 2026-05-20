package com.pixelpulse.app

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_logo)

        val tapToStartText: TextView = findViewById(R.id.tapToStartText)
        val blinkAnim = AnimationUtils.loadAnimation(this, R.anim.blink)
        tapToStartText.startAnimation(blinkAnim)

        val rootLayout: ConstraintLayout = findViewById(R.id.rootLayout)
        rootLayout.setOnClickListener {
            openAuthChoice()
        }
    }

    private fun openAuthChoice() {
        startActivity(Intent(this, SloganActivity::class.java))
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }

    override fun onPause() {
        super.onPause()
        findViewById<TextView>(R.id.tapToStartText).clearAnimation()
    }

    override fun onResume() {
        super.onResume()
        val tapToStartText: TextView = findViewById(R.id.tapToStartText)
        val blinkAnim = AnimationUtils.loadAnimation(this, R.anim.blink)
        tapToStartText.startAnimation(blinkAnim)
    }
}
