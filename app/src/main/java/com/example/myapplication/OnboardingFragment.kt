package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment

class OnboardingFragment : Fragment() {

    companion object {
        private const val ARG_PAGE = "page"

        fun newInstance(page: Int): OnboardingFragment {
            return OnboardingFragment().apply {
                arguments = Bundle().apply { putInt(ARG_PAGE, page) }
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_onboarding, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val page = arguments?.getInt(ARG_PAGE) ?: 0

        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val tvSubtitle = view.findViewById<TextView>(R.id.tvSubtitle)
        val marketplaceList = view.findViewById<LinearLayout>(R.id.marketplaceList)
        val bonusCard = view.findViewById<LinearLayout>(R.id.bonusCard)
        val page1Illustration = view.findViewById<ImageView>(R.id.page1Illustration)
        val page2Illustration = view.findViewById<ImageView>(R.id.page2Illustration)
        val aiIllustration = view.findViewById<ImageView>(R.id.aiIllustration)
        val walletIllustration = view.findViewById<ImageView>(R.id.walletIllustration)

        // Скрываем всё по умолчанию
        marketplaceList.visibility = View.GONE
        bonusCard.visibility = View.GONE
        page1Illustration.visibility = View.GONE
        page2Illustration.visibility = View.GONE
        aiIllustration.visibility = View.GONE
        walletIllustration.visibility = View.GONE

        when (page) {
            0 -> {
                tvTitle.text = getString(R.string.ob1_title)
                tvSubtitle.text = getString(R.string.ob1_subtitle)
                page1Illustration.visibility = View.VISIBLE
            }
            1 -> {
                tvTitle.text = getString(R.string.ob1_title)
                tvSubtitle.text = getString(R.string.ob1_subtitle)
                page2Illustration.visibility = View.VISIBLE
            }
            2 -> {
                tvTitle.text = getString(R.string.ob3_title)
                tvSubtitle.text = getString(R.string.ob3_subtitle)
                aiIllustration.visibility = View.VISIBLE
            }
            3 -> {
                tvTitle.text = getString(R.string.ob4_title)
                tvSubtitle.text = getString(R.string.ob4_subtitle)
                walletIllustration.visibility = View.VISIBLE
            }
        }
    }
}
