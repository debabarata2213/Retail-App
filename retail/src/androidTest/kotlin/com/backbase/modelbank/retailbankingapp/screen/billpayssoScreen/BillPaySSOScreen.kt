package com.backbase.modelbank.retailbankingapp.screen.billpayssoScreen

import com.backbase.modelbank.retailbankingapp.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import com.backbase.android.retail.journey.billPaySso.R as BillPaySsoR

object BillPaySSOScreen : Screen<BillPaySSOScreen>() {

    private val billPayTxt = KTextView { withContentDescription(R.string.usApp_moveMoney_item_billPaySso_title) }
    private val billPaySSOIDWebView = KView { withId(BillPaySsoR.id.webView) }
    private val billPayTitle =
        KTextView { withContentDescription(com.backbase.android.uitest.screen.R.string.bpsj_sso_screen_title) }


    fun assertBillPayTitle() {
        billPayTitle.isDisplayed()
    }

    fun openBillPay() {
        billPayTxt.click()
    }

    fun verifyBillPaySSO() {
        billPaySSOIDWebView.isDisplayed()
    }
}
