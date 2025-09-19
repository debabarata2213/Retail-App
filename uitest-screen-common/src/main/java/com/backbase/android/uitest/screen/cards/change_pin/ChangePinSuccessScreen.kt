package com.backbase.android.uitest.screen.cards.change_pin

import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.cards.CardsSuccessBaseScreen

object ChangePinSuccessScreen : CardsSuccessBaseScreen() {
    fun validateChangePinSuccessScreen() {
        validateSuccessScreen(
            title = R.string.cardsManagement_changePin_successScreen_labels_title,
            message = R.string.cardsManagement_changePin_successScreen_labels_subtitle
        )
        checkIfToolbarIsDisplayed(R.string.cardsManagement_changePin_successScreen_navigation_close_contentDescription)
    }
}
