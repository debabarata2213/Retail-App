package com.backbase.modelbank.retailbankingapp.screen.aboutyou

import com.backbase.android.flow.aboutyou.R
import com.backbase.android.flow.testing.ui.view.replaceText
import com.backbase.android.flow.testing.ui.view.viewWithIdAndIndex
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.text.KButton

fun aboutYouPage(func: AboutYouPage.() -> Unit): AboutYouPage =
    AboutYouPage().assertOn().apply(func)

class AboutYouPage {
    fun assertOn(): AboutYouPage {
        return this
    }

    fun clickContinueButton() {
        continueButton.click()
    }

    fun checkContinueButtonIsDisplayed() {
        continueButton.isDisplayed()
    }

    fun checkFirstNameFieldIsDisplayed() {
        firstNameField.isDisplayed()
    }

    fun checkLastNameFieldIsDisplayed() {
        lastNameField.isDisplayed()
    }

    fun fillAllAboutYouData(
        name: String,
        lastName: String,
        monthOfBirth: String,
        dayOfBirth: String,
        yearOfBirth: String
    ) {
        fillFirstName(name)
        fillLastName(lastName)
        fillDOB(monthOfBirth, dayOfBirth, yearOfBirth)
    }

    private fun fillFirstName(name: String) = firstNameField.replaceText(name)
    private fun fillLastName(lastName: String) = lastNameField.replaceText(lastName)
    private fun fillDOB(month: String, day: String, year: String) {
        dobMonthField.replaceText(month)
        dobDayField.replaceText(day)
        dobYearField.replaceText(year)
    }

    companion object {
        val firstNameField = KEditText { withId(R.id.txtFirstName) }
        val lastNameField = KEditText { withId(R.id.txtLastName) }
        private val dobMonthField = viewWithIdAndIndex(com.backbase.android.flow.common.R.id.txtDateFirst, 0)
        private val dobDayField = viewWithIdAndIndex(com.backbase.android.flow.common.R.id.txtDateSecond, 0)
        private val dobYearField = viewWithIdAndIndex(com.backbase.android.flow.common.R.id.txtDateThird, 0)
        val continueButton = KButton { withId(R.id.btnContinue) }
    }
}
