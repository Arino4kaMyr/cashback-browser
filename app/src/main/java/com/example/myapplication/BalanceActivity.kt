package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.view.ViewTreeObserver
import android.widget.Button
import android.widget.FrameLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BalanceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_balance)

        val btnClose = findViewById<TextView>(R.id.btnClose)
        btnClose.setOnClickListener { finish() }

        val btnClaimBonus = findViewById<Button>(R.id.btnClaimBonus)
        btnClaimBonus.setOnClickListener {
            Toast.makeText(this, "5 ₽ начислено! 🎉", Toast.LENGTH_SHORT).show()
        }

        animateProgressBar("progress_25", 150f / 600f)
    }

    private fun animateProgressBar(tag: String, fraction: Float) {
        val progressBar = window.decorView.findViewWithTag<View>(tag) ?: return
        val parent = progressBar.parent as? FrameLayout ?: return
        parent.viewTreeObserver.addOnGlobalLayoutListener(object :
            ViewTreeObserver.OnGlobalLayoutListener {
            override fun onGlobalLayout() {
                parent.viewTreeObserver.removeOnGlobalLayoutListener(this)
                val params = progressBar.layoutParams
                params.width = (parent.width * fraction).toInt()
                progressBar.layoutParams = params
            }
        })
    }
}
