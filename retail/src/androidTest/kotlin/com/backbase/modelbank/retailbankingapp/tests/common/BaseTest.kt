package com.backbase.modelbank.retailbankingapp.tests.common

import android.os.Build
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.rule.GrantPermissionRule
import com.backbase.android.uitest.screen.common.UITestType
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.common.ignoreAuthentication
import com.backbase.modelbank.retailbankingapp.RetailActivity
import com.backbase.modelbank.retailbankingapp.RetailApplication
import com.backbase.modelbank.retailbankingapp.screen.locale_selector.LocaleSelectorScreen
import com.backbase.modelbank.retailbankingapp.screen.self_enrollment.SelfEnrollmentScreen
import com.kaspersky.components.alluresupport.withForcedAllureSupport
import com.kaspersky.kaspresso.kaspresso.Kaspresso
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import org.junit.Before
import org.junit.Rule
import org.junit.rules.RuleChain
import org.koin.core.context.GlobalContext
import org.koin.dsl.module

open class BaseTest : TestCase(
    kaspressoBuilder = Kaspresso.Builder.withForcedAllureSupport()
) {

    val context = InstrumentationRegistry.getInstrumentation().context

    val userData = getUserContent(context, "identityAuthenticationCredentials.json")

    @get:Rule
    val screenRecordingRule: RuleChain = ScreenRecordingRuleChain()

    @get:Rule
    val mRuntimePermissionRule: GrantPermissionRule =
        if (Build.VERSION.SDK_INT >= 33) {
            GrantPermissionRule.grant(
                android.Manifest.permission.WRITE_EXTERNAL_STORAGE,
                android.Manifest.permission.POST_NOTIFICATIONS,
                android.Manifest.permission.ACCESS_FINE_LOCATION
            )

        } else {
            GrantPermissionRule.grant(
                android.Manifest.permission.WRITE_EXTERNAL_STORAGE,
                android.Manifest.permission.ACCESS_FINE_LOCATION
            )
        }

    @get:Rule
    val screenShotRule: RuleChain = ScreenShotRuleChain()

    @get:Rule
    val appInitializationRule = RetailApplication.InitializationRule()

    open val testType: UITestType = UITestType.RegularUITest
    var userName =  userData.username

    private fun loadTestTypeToKoin() {
        GlobalContext.get().loadModules(
            listOf(module {
                single { testType }
            }),
            allowOverride = true
        )
    }

    @Before
    open fun launchApp() {
        loadTestTypeToKoin()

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
                    userName,
                    password = userData.password,
                    passcode = userData.passcode
                )
            }
        }
    }
}
