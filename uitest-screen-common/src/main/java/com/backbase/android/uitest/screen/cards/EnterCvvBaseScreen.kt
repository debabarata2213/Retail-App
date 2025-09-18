package com.backbase.android.uitest.screen.cards

import androidx.annotation.StringRes
import androidx.test.espresso.matcher.ViewMatchers
import com.backbase.android.retail.journey.cardsmanagement.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matchers.anyOf

open class EnterCvvBaseScreen : Screen<EnterCvvBaseScreen>() {
    private val cardView = KView { withMatcher(
        anyOf(
            ViewMatchers.withId(R.id.cardsManagementJourney_activateCardCvvScreen_card),
            ViewMatchers.withId(R.id.cardsManagementJourney_enterCvvScreen_paymentCard)
        )
    )}
    private val messageTxt = KTextView { withMatcher(
        anyOf(
            ViewMatchers.withId(R.id.cardsManagementJourney_activateCardCvvScreen_message),
            ViewMatchers.withId(R.id.cardsManagementJourney_enterCvvScreen_message)
        )
    )}
    private val descriptionTxt = KTextView { withMatcher(
        anyOf(
            ViewMatchers.withId(R.id.cardsManagementJourney_activateCardCvvScreen_description),
            ViewMatchers.withId(R.id.cardsManagementJourney_enterCvvScreen_description)
        )
    )}
    private val cvvInputView =  KView { withMatcher(
        anyOf(
            ViewMatchers.withId(R.id.cardsManagementJourney_activateCardCvvScreen_cvvPasscode),
            ViewMatchers.withId(R.id.cardsManagementJourney_enterCvvScreen_cvvPasscode)
        )
    )}
    private val numericKeyboardView =  KView { withMatcher(
        anyOf(
            ViewMatchers.withId(R.id.cardsManagementJourney_activateCardCvvScreen_passcodeKeyboard),
            ViewMatchers.withId(R.id.cardsManagementJourney_enterCvvScreen_passcodeKeyboard)
        )
    )}


    fun validateEnterCvvScreen(@StringRes message: Int, @StringRes description: Int) {
        cardView.isDisplayed()
        messageTxt {
            isDisplayed()
            hasText(message)
        }
        descriptionTxt {
            isDisplayed()
            hasText(description)
        }
        cvvInputView.isDisplayed()
        numericKeyboardView.isDisplayed()
    }

    fun enterCvv(cvv: String) {
        for (char in cvv) {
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