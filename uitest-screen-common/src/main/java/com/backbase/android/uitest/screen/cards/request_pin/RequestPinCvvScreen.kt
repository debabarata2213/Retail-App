package com.backbase.android.uitest.screen.cards.request_pin

import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.cards.EnterCvvBaseScreen
import io.github.kakaocup.kakao.text.KTextView

object RequestPinCvvScreen: EnterCvvBaseScreen() {
    private val backBtn =
        KTextView { withContentDescription(
            R.string.cardsManagement_entercvv_navigation_back_contentDescription
        ) }
    private val screenTitleTxt =
        KTextView { withText(R.string.cardsManagement_entercvv_requestpin_labels_title) }

    fun validateToolbar() {
        backBtn.isDisplayed()
        screenTitleTxt.isDisplayed()
    }

    fun validateScreenContent() {
        validateEnterCvvScreen(
            message = R.string.cardsManagement_entercvv_requestpin_labels_message,
            description = R.string.cardsManagement_entercvv_requestpin_labels_description
        )
    }
}
