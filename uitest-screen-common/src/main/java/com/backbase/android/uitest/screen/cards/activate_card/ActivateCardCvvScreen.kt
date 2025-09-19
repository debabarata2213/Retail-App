package com.backbase.android.uitest.screen.cards.activate_card

import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.cards.EnterCvvBaseScreen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

fun ActivateCardCvvScreen(func: ActivateCardCvvScreen.() -> Unit): ActivateCardCvvScreen {
    return ActivateCardCvvScreen().apply(func)
}

class ActivateCardCvvScreen : EnterCvvBaseScreen() {
    private val screenTitleTxt = KTextView { withText(R.string.cardsManagement_activateCard_activateCardCvvScreen_labels_screenTitle) }
    private val backBtn = KButton { withContentDescription(R.string.cardsManagement_activateCard_activateCardCvvScreen_navigation_back_contentDescription) }
    private val activateCardBtn = KButton { withId(R.id.cardsManagementJourney_activateCardCvvScreen_activateCardButton) }

    fun validateTopBar() {
        screenTitleTxt.isDisplayed()
        backBtn.isDisplayed()
    }

    fun validateActivateCardScreen() {
        this.validateEnterCvvScreen(
            message = R.string.cardsManagement_activateCard_activateCardCvvScreen_labels_message,
            description = R.string.cardsManagement_activateCard_activateCardCvvScreen_labels_description
        )
        activateCardBtn.isDisplayed()
    }

    fun tapActivateButton() {
        activateCardBtn {
            isDisplayed()
            click()
        }
    }
}
