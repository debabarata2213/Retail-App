package com.backbase.modelbank.retailbankingapp.screen.cards

import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.cards.CardsSuccessBaseScreen
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.image.KImageView


fun AddedToWalletSuccessScreen(func: AddedToWalletSuccessScreen.() -> Unit): AddedToWalletSuccessScreen {
    return AddedToWalletSuccessScreen().apply(func)
}

class AddedToWalletSuccessScreen : CardsSuccessBaseScreen() {

    private val closeBtn = KView { withContentDescription(R.string.cardsManagement_success_pushCardToWalletSuccessScreen_navigation_close_contentDescription) }
    private val firstInfoImg = KImageView { withId(R.id.cards_management_journey_push_card_to_wallet_additional_info_first_icon) }
    private val secondInfoImg = KImageView { withId(R.id.cards_management_journey_push_card_to_wallet_additional_info_second_icon) }

    fun validateAddedToWalletSuccessScreen() {
        validateSuccessScreen(
            title = R.string.cardsManagement_success_pushCardToWalletSuccessScreen_labels_title,
            message = R.string.cardsManagement_success_pushCardToWalletSuccessScreen_labels_subtitle
        )
        closeBtn.isDisplayed()
        firstInfoImg.isDisplayed()
        secondInfoImg.isDisplayed()
    }
}