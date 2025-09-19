package com.backbase.android.uitest.screen.cards.replace_card

import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.cards.CardsSuccessBaseScreen
import io.github.kakaocup.kakao.text.KButton

fun ReplaceCardSuccessScreen(func: ReplaceCardSuccessScreen.() -> Unit): ReplaceCardSuccessScreen {
    return ReplaceCardSuccessScreen().apply(func)
}

class ReplaceCardSuccessScreen : CardsSuccessBaseScreen() {
    private val closeBtn = KButton { withContentDescription(R.string.cardsManagement_replacecard_success_navigation_close_contentDescription) }

    fun validateReplaceCardSuccessScreen() {
        closeBtn.isDisplayed()
        validateSuccessScreen(
            title = R.string.cardsManagement_replacecard_success_labels_title,
            message = R.string.cardsManagement_replacecard_success_labels_subtitle
        )
    }
}
