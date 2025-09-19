package com.backbase.android.uitest.screen.cards.change_pin

import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.common.hasTextIgnoringCase
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object ConfirmPinScreen : Screen<ConfirmPinScreen>() {

    private val backBtn =
        KTextView { withContentDescription(R.string.cardsManagement_confirmPin_navigation_back_contentDescription) }
    private val screenTitleTxt =
        KTextView { withText(R.string.cardsManagement_confirmPin_labels_title) }
    private val cardTypeTxt = KTextView { withId(R.id.card_type_text_view) }
    private val confirmPinBtn =
        KTextView { withText(R.string.cardsManagement_confirmPin_buttons_confirmButtonCaption) }
    private val numericKeyboardView =
        KView { withId(R.id.cardsManagementJourney_confirmPinScreen_passcodeKeyboard) }

    fun validateToolbar() {
        backBtn.isDisplayed()
        screenTitleTxt.isDisplayed()
    }

    fun validateCardNumber(cardNumber: String) {
        KTextView {
            withId(R.id.card_pan_text_view)
            containsText(cardNumber)
        }.isDisplayed()
    }

    fun validateCardType(cardType: String) {
        cardTypeTxt.isDisplayed()
        cardTypeTxt.hasTextIgnoringCase(cardType)
    }

    fun checkIfMessageIsDisplayed() {
        KTextView {
            withText(R.string.cardsManagement_confirmPin_labels_message)
        }.isDisplayed()
    }

    fun confirmNewPin(pin: String) {
        for (char in pin) {
            numericKeyboardView {
                val keyBtn = KButton { withText(char.toString()) }
                keyBtn {
                    isDisplayed()
                    click()
                }
            }
        }
    }

    fun tapOnConfirmNewPin() {
        confirmPinBtn.isDisplayed()
        confirmPinBtn.click()
    }
}
