package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2

class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var dotsLayout: LinearLayout
    private lateinit var btnAction: Button
    private lateinit var tvSkip: TextView

    private val dots = mutableListOf<View>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        viewPager = findViewById(R.id.viewPager)
        dotsLayout = findViewById(R.id.dotsLayout)
        btnAction = findViewById(R.id.btnAction)
        tvSkip = findViewById(R.id.tvSkip)

        viewPager.adapter = OnboardingAdapter(this)

        setupDots(0)

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                updateDots(position)
                updateButton(position)
            }
        })

        btnAction.setOnClickListener {
            val current = viewPager.currentItem
            if (current < 3) {
                viewPager.currentItem = current + 1
            } else {
                finishOnboarding()
            }
        }

        tvSkip.setOnClickListener {
            finishOnboarding()
        }
    }

    private fun setupDots(activeIndex: Int) {
        dotsLayout.removeAllViews()
        dots.clear()

        repeat(4) { i ->
            val segment = View(this).apply {
                val params = LinearLayout.LayoutParams(0, 5.dpToPx(), 1f).apply {
                    setMargins(3.dpToPx(), 0, 3.dpToPx(), 0)
                }
                layoutParams = params
                setBackgroundResource(
                    if (i <= activeIndex) R.drawable.bg_button_accent else R.drawable.bg_task_icon
                )
            }
            dotsLayout.addView(segment)
            dots.add(segment)
        }
    }

    private fun updateDots(activeIndex: Int) {
        dots.forEachIndexed { i, segment ->
            segment.setBackgroundResource(
                if (i <= activeIndex) R.drawable.bg_button_accent else R.drawable.bg_task_icon
            )
        }
    }

    private fun updateButton(position: Int) {
        btnAction.text = when (position) {
            0, 1 -> getString(R.string.btn_next)
            2 -> getString(R.string.btn_start_shopping)
            3 -> getString(R.string.btn_start)
            else -> getString(R.string.btn_next)
        }
        tvSkip.visibility = if (position == 3) View.INVISIBLE else View.VISIBLE
    }

    private fun finishOnboarding() {
        getSharedPreferences("app_prefs", MODE_PRIVATE)
            .edit()
            .putBoolean("onboarding_done", true)
            .apply()

        startActivity(Intent(this, HomeActivity::class.java))
        finish()
    }

    private fun Int.dpToPx(): Int =
        (this * resources.displayMetrics.density).toInt()

    inner class OnboardingAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
        override fun getItemCount() = 4
        override fun createFragment(position: Int): Fragment =
            OnboardingFragment.newInstance(position)
    }
}
