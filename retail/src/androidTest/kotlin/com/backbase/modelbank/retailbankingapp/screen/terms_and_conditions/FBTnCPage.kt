package com.backbase.modelbank.retailbankingapp.screen.terms_and_conditions

import com.backbase.android.flow.testing.ui.view.click
import com.backbase.android.flow.testing.ui.view.isDisplayed
import com.backbase.android.flow.testing.ui.view.viewWithId
import com.backbase.android.flow.fb_terms_and_conditions.R

fun fBTnCPage(func: FBTnCPage.() -> Unit): FBTnCPage =
    FBTnCPage().assertOn().apply(func)

class FBTnCPage {

    fun assertOn(): FBTnCPage {
        return this
    }

    fun checkDescriptionIsDisplayed() {
        txtDescription.isDisplayed()
    }

    fun checkTermsAndConditionsIsDisplayed() {
        clTermsAndConditions.isDisplayed()
    }

    fun checkTermsAndConditionsTextIsDisplayed() {
        txt_tnc.isDisplayed()
    }

    fun checkTermsAndConditionsCheckboxIsDisplayed() {
        cb_tnc.isDisplayed()
    }

    fun checkContinueButtonIsDisplayed() {
        btnContinue.isDisplayed()
    }

    fun checkParentRadioButtonIsDisplayed() {
        radioParent.isDisplayed()
    }

    fun checkLegalGuardianRadioButtonIsDisplayed() {
        radioLegalGuardian.isDisplayed()
    }

    fun selectLegalGuardian() {
        radioLegalGuardian.click()
    }

    fun clickTermsAndConditions() {
        cb_tnc.click()
    }

    fun selectParent() {
        radioParent.click()
    }

    fun clickContinueButton() {
        btnContinue.click()
    }

    companion object {
        private val radioParent = viewWithId(R.id.radioParent)
        private val radioLegalGuardian = viewWithId(R.id.radioLegalGuardian)
        private val txtDescription = viewWithId(R.id.txtDescription)
        //TODO: Check if this is the correct it
        private val clTermsAndConditions = viewWithId(R.id.btnContinue)
        private val cb_tnc = viewWithId(R.id.cb_tnc)
        private val txt_tnc = viewWithId(R.id.txt_tnc)
        private val btnContinue = viewWithId(R.id.btnContinue)
    }
}