package com.backbase.android.uitest.screen.cards.new_card_product

import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.cards.AddressConfirmationBaseScreen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

fun NewCardAddressConfirmationScreen(func: NewCardAddressConfirmationScreen.() -> Unit): NewCardAddressConfirmationScreen {
    return NewCardAddressConfirmationScreen().apply(func)
}

class NewCardAddressConfirmationScreen : AddressConfirmationBaseScreen() {
    private val screenTitleTxt = KTextView { withText(R.string.cardsManagement_newCard_newCardAddressConfirmationScreen_labels_title) }
    private val backBtn = KButton { withContentDescription(R.string.cardsManagement_newCard_newCardAddressConfirmationScreen_labels_navigationBack_contentDescription) }
    private val deliveryFeeSectionTitleTxt = KTextView { withId(R.id.cardsManagementJourney_newCardAddressConfirmationScreen_deliveryFeeTitleTextView) }
    private val deliveryFeeValueTxt = KTextView { withId(R.id.cardsManagementJourney_newCardAddressConfirmationScreen_deliveryFeeSubtitleTextView) }
    private val orderNewCardBtn = KButton { withId(R.id.cardsManagementJourney_newCardAddressConfirmationScreen_button) }

    fun validateToolbar() {
        backBtn.isDisplayed()
        screenTitleTxt.isDisplayed()
    }

    fun validateDeliveryDetails() {
        validateDeliveryAddressSection(R.string.cardsManagement_newCard_newCardAddressConfirmationScreen_labels_deliveryAddress)
        validateDeliveryTimeSection(R.string.cardsManagement_newCard_newCardAddressConfirmationScreen_labels_deliveryTime)
        deliveryFeeSectionTitleTxt {
            isDisplayed()
            hasText(R.string.cardsManagement_newCard_newCardAddressConfirmationScreen_labels_deliveryFee)
        }
        deliveryFeeValueTxt {
            isDisplayed()
            hasAnyText()
        }
    }

    fun tapOnOrderNewCardButton() {
        orderNewCardBtn{
            isDisplayed()
            isClickable()
            click()
        }
    }
}
