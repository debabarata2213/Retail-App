package com.backbase.modelbank.retailbankingapp.screen.pockets

import com.backbase.android.retail.journey.pockets.R
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import org.hamcrest.CoreMatchers.endsWith
import java.util.concurrent.TimeUnit

object NewPocketScreen : Screen<NewPocketScreen>(){

    private val amountInput = KEditText { withClassName(endsWith("EditText")) }
    private val continueBtn = KButton { withId(R.id.pocketsJourney_tutorialScreen_nextAction) }
    private val nameInput = KEditText { withId(R.id.pocketsJourney_createPocketImageAndNameScreen_textNameInput) }
    private val createBtn = KButton { withId(R.id.pocketsJourney_createPocketGoalScreen_nextAction) }
    private val confirmBtn = KButton { withId(R.id.pocketsJourney_pocketCreationReviewScreen_confirmAction) }
    private val successBtn = KButton { withId(R.id.pocketsJourney_successScreen_button) }

    fun typePocketName(value: String) {
        nameInput.typeText(value)
    }

    fun tapPocketCreationPocketImageAndNameContinue() {
        KButton{ withId(R.id.pocketsJourney_createPocketImageAndNameScreen_nextAction) }.click()
    }

    fun tapContinuePocketCreationPocketGoal() {
        createBtn.click()
    }

    fun tapConfirm() {
        confirmBtn.click()
    }

    fun tapViewPocketOnSuccess() {
        successBtn {
            isDisplayed()
            click()
        }
    }

    fun typeAmount(amount: String) {
        amountInput.replaceText(amount)
        closeSoftKeyboard()
    }
}