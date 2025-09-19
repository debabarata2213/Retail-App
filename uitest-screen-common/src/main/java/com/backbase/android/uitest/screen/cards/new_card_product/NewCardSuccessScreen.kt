package com.backbase.android.uitest.screen.cards.new_card_product

import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.cards.CardsSuccessBaseScreen
import io.github.kakaocup.kakao.text.KButton

fun NewCardSuccessScreen(func: NewCardSuccessScreen.() -> Unit): NewCardSuccessScreen {
    return NewCardSuccessScreen().apply(func)
}

class NewCardSuccessScreen : CardsSuccessBaseScreen() {

    private val closeBtn = KButton { withContentDescription(R.string.cardsManagement_newCard_newCardSuccessScreen_navigation_close_contentDescription) }

    fun validatePhysicalCardSuccessScreen() {
        validateSuccessScreen(
            title = R.string.cardsManagement_newCard_newCardSuccessScreen_labels_physical_title,
            message = R.string.cardsManagement_newCard_newCardSuccessScreen_labels_physical_subtitle
        )
        closeBtn.isDisplayed()
    }

    fun validateVirtualCardSuccessScreen() {
        validateSuccessScreen(
            title = R.string.cardsManagement_newCard_newCardSuccessScreen_labels_virtual_title,
            message = R.string.cardsManagement_newCard_newCardSuccessScreen_labels_virtual_subtitle
        )
        closeBtn.isDisplayed()
    }
}
