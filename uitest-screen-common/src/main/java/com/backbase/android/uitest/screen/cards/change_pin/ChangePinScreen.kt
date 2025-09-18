package com.backbase.android.uitest.screen.cards.change_pin

import com.backbase.android.retail.journey.cardsmanagement.R
import com.backbase.android.uitest.screen.common.hasTextIgnoringCase
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object ChangePinScreen : Screen<ChangePinScreen>() {

    private val backBtn =
        KTextView { withContentDescription(R.string.cardsManagement_changePin_navigation_back_contentDescription) }
    private val cardTypeTxt = KTextView { withId(R.id.card_type_text_view) }
    private val screenTitleTxt =
        KTextView { withText(R.string.cardsManagement_changePin_labels_title) }
    private val numericKeyboardView =
        KView { withId(R.id.cardsManagementJourney_changePinScreen_passcodeKeyboard) }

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

    fun validateToolbar() {
        backBtn.isDisplayed()
        screenTitleTxt.isDisplayed()
    }

    fun validateMessageAndDescription() {
        KTextView {
            withId(R.id.cardsManagementJourney_changePinScreen_message)
            withText(R.string.cardsManagement_changePin_labels_message)
        }.isDisplayed()
        KTextView {
            withId(R.id.cardsManagementJourney_changePinScreen_description)
            withText(R.string.cardsManagement_changePin_labels_description)
        }.isDisplayed()
    }

    fun enterNewPin(newPin: String) {
        for (char in newPin) {
            numericKeyboardView {
                val keyBtn = KButton { withText(char.toString()) }
                keyBtn {
                    isDisplayed()
                    click()
                }
            }
        }
    }
}
