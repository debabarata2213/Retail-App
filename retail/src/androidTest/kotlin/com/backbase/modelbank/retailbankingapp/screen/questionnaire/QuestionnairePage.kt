package com.backbase.modelbank.retailbankingapp.screen.questionnaire

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.matcher.ViewMatchers.isAssignableFrom
import com.backbase.android.flow.questionnaire.R
import com.backbase.android.flow.testing.ui.view.checkIsDisplayed
import com.backbase.android.flow.testing.ui.view.click
import com.backbase.android.flow.testing.ui.view.replaceText
import com.backbase.android.flow.testing.ui.view.viewWithId
import com.google.android.material.textfield.TextInputEditText
import androidx.test.espresso.matcher.ViewMatchers.*
import com.backbase.android.flow.testing.ui.view.isDisplayed
import org.hamcrest.Matchers.allOf


fun questionnairePage(func: QuestionnairePage.() -> Unit) =
    QuestionnairePage().assertOn().apply(func)

class QuestionnairePage {

    private val continueButton = viewWithId(R.id.btnContinue)
    private val inputIdentificationNumber = onView(
        allOf(
            isAssignableFrom(TextInputEditText::class.java),
            withEffectiveVisibility(Visibility.VISIBLE)
        )
    )

    fun assertOn(): QuestionnairePage {
        continueButton.checkIsDisplayed()
        return this
    }

    fun checkIdentificationNumberFieldIsDisplayed() {
        inputIdentificationNumber.isDisplayed()
    }

    fun fillIdentificationNumber(identificationNumber: String) {
        inputIdentificationNumber.replaceText(identificationNumber)
    }

    fun clickSubmitButton() = continueButton.click()

}