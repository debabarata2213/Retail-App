package com.backbase.android.uitest.screen.cards

import androidx.annotation.StringRes
import com.backbase.android.retail.journey.cardsmanagement.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

open class CardsSuccessBaseScreen : Screen<CardsSuccessBaseScreen>() {

    private val doneBtn = KButton { withId(R.id.cardsManagementJourney_successScreen_button) }
    private val successScreenTitleTxt = KTextView {
        isDescendantOfA { withId(R.id.cardsManagementJourney_successScreen_stateView) }
        withId(R.id.title)
    }
    private val successScreenMessageTxt = KTextView {
        isDescendantOfA { withId(R.id.cardsManagementJourney_successScreen_stateView) }
        withId(R.id.message)
    }

    fun checkIfToolbarIsDisplayed(@StringRes contentDescription: Int) {
        KView { withContentDescription(contentDescription) }.isDisplayed()
    }

    protected fun validateSuccessScreen(@StringRes title: Int, @StringRes message: Int) {
        successScreenTitleTxt {
            isDisplayed()
            hasText(title)
        }
        successScreenMessageTxt {
            isDisplayed()
            hasText(message)
        }
        doneBtn.isDisplayed()
    }

    fun tapOnDoneButton() {
        doneBtn {
            isDisplayed()
            isClickable()
            click()
        }
    }
}