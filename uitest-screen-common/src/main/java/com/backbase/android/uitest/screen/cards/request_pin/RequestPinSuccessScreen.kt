package com.backbase.android.uitest.screen.cards.request_pin

import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.cards.CardsSuccessBaseScreen

object RequestPinSuccessScreen : CardsSuccessBaseScreen() {
    fun validateRequestPinSuccessScreen() {
        validateSuccessScreen(
            title = R.string.cardsManagement_requestPin_successScreen_labels_title,
            message = R.string.cardsManagement_requestPin_successScreen_labels_subtitle
        )
        checkIfToolbarIsDisplayed(R.string.cardsManagement_requestPin_successScreen_navigation_close_contentDescription)
    }
}
