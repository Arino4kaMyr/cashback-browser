package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewTreeObserver
import android.widget.FrameLayout
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        animateProgressBar("progress_24", 145f / 600f)

        val navBalance = findViewById<LinearLayout>(R.id.navBalance)
        navBalance.setOnClickListener {
            startActivity(Intent(this, BalanceActivity::class.java))
        }

        val welcomeCard = findViewById<LinearLayout>(R.id.welcomeCard)
        welcomeCard.setOnClickListener {
            startActivity(Intent(this, BalanceActivity::class.java))
        }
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
