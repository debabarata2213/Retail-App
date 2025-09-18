package com.backbase.android.uitest.screen.cards.activate_card

import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.cards.CardsSuccessBaseScreen
import io.github.kakaocup.kakao.text.KButton

fun ActivateCardSuccessScreen(func: ActivateCardSuccessScreen.() -> Unit): ActivateCardSuccessScreen {
    return ActivateCardSuccessScreen().apply(func)
}

class ActivateCardSuccessScreen : CardsSuccessBaseScreen() {

    private val closeBtn = KButton { withContentDescription(R.string.cardsManagement_activateCard_successScreen_navigation_close_contentDescription) }

    fun validateCardActivatedSuccessScreen() {
        validateSuccessScreen(
            title = R.string.cardsManagement_activateCard_successScreen_labels_title,
            message = R.string.cardsManagement_activateCard_successScreen_labels_subtitle
        )
        closeBtn.isDisplayed()
    }
}
