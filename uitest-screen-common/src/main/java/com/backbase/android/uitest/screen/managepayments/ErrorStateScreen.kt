package com.backbase.android.uitest.screen.managepayments

import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import com.backbase.android.business.journey.managepayments.R

object ErrorStateScreen : Screen<ErrorStateScreen>() {

    private val screenTitle = KTextView {
        withId(R.id.title)
        withParent {
            withId(R.id.errorStateView)
            withSibling {
                withId(R.id.paymentsList)
            }
        }
    }

    fun hasTitle(title: String) {
        screenTitle.isDisplayed()
        screenTitle.hasText(title)
    }
}
