package com.backbase.modelbank.retailbankingapp.tests.authentication.common

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.common.ignoreAuthentication
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.util.MailosaurHelper
import com.backbase.modelbank.retailbankingapp.BuildConfig
import com.backbase.modelbank.retailbankingapp.RetailActivity
import com.backbase.modelbank.retailbankingapp.screen.locale_selector.LocaleSelectorScreen
import com.backbase.modelbank.retailbankingapp.screen.self_enrollment.SelfEnrollmentScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.tests.common.getUserContent

open class IdentityBaseTest : BaseTest() {

    companion object {
        @JvmStatic
        protected val IDENTITY_MAILOSAUR_EMAIL = "android-identity@wfuaymrt.mailosaur.net"
        private const val IDENTITY_MAILOSAUR_SERVER_ID = "wfuaymrt"
    }

    protected val userCredentials = runCatching {
        getUserContent(context, "identityMobileAuthenticationCredentials.json")
    }.getOrDefault(userData)

    protected val mailosaurHelper = MailosaurHelper(
        apiKey = BuildConfig.IDENTITY_MAILOSAUR_API_KEY,
        serverId = IDENTITY_MAILOSAUR_SERVER_ID
    )

    protected val employeeAdminUsername = when (BuildConfig.FLAVOR) {
        "1rtDev" -> "rndde-mbdev-UFISA02"
        "1rtStg" -> "ref-mb-stg-UFISA02"
        "1rtProd" -> "ref-mb-stable-UFISA02"
        else -> "ref-mb-stg-UFISA02"
    }

    override fun launchApp() {
        application(appInitializationRule) {
            launch<RetailActivity>()
            if (!testType.ignoreAuthentication()) {
                LocaleSelectorScreen {
                    tapOnContinue()
                }

                SelfEnrollmentScreen {
                    login()
                }

                authenticate(
                    userCredentials.username,
                    password = userCredentials.password,
                    passcode = userCredentials.passcode
                )

                MainBottomMenuScreen {
                    screenIsDisplayed()
                }
            }
        }
    }
}