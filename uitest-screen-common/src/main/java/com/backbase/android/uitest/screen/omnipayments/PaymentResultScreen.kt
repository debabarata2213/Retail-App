package com.backbase.android.uitest.screen.omnipayments

import androidx.annotation.StringRes
import com.backbase.android.business.journey.omnipayments.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object PaymentResultScreen: Screen<PaymentResultScreen>() {

    private val doneButton = KButton { withId(R.id.continueButton) }
    private val title = KTextView {
        withId(R.id.title)
        withParent { withId(R.id.stateview) }
        isDescendantOfA { withId(R.id.stateview_container) }
    }

    fun hasTitle(@StringRes expectedTitle: Int) {
        title.hasText(expectedTitle)
    }

    fun clickDoneButton() {
        doneButton.click()
    }
}