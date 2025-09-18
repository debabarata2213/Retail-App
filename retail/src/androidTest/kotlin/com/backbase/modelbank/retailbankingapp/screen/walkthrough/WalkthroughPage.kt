package com.backbase.modelbank.retailbankingapp.screen.walkthrough

import com.backbase.android.flow.testing.ui.view.checkIsDisplayed
import com.backbase.android.flow.testing.ui.view.click
import com.backbase.android.flow.testing.ui.view.viewWithId
import com.backbase.android.flow.walkthrough.R


fun walkthroughPage(func: WalkthroughPage.() -> Unit): WalkthroughPage =
    WalkthroughPage().assertOn().apply(func)

class WalkthroughPage {
    fun assertOn(): WalkthroughPage {
        return this
    }

    fun clickNextButton() = nextButton.click()
    fun checkNextButtonIsDisplayed() = nextButton.checkIsDisplayed()

    companion object {
        private val nextButton = viewWithId(R.id.btnNext)
    }
}