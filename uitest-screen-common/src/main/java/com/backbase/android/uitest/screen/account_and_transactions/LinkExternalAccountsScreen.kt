package com.backbase.android.uitest.screen.account_and_transactions

import android.view.InputDevice
import android.view.MotionEvent
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.GeneralClickAction
import androidx.test.espresso.action.Press
import androidx.test.espresso.action.Tap
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.web.assertion.WebViewAssertions.webMatches
import androidx.test.espresso.web.model.Atoms.script
import androidx.test.espresso.web.sugar.Web.onWebView
import androidx.test.espresso.web.webdriver.DriverAtoms.findElement
import androidx.test.espresso.web.webdriver.DriverAtoms.getText
import androidx.test.espresso.web.webdriver.DriverAtoms.webClick
import androidx.test.espresso.web.webdriver.Locator
import com.backbase.android.retail.journey.accounts_and_transactions.R
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.screen.Screen
import org.hamcrest.CoreMatchers.equalTo
import org.hamcrest.Matchers.containsString
import org.hamcrest.core.IsNull.notNullValue
import java.util.concurrent.TimeUnit

object LinkExternalAccountsScreen : Screen<LinkExternalAccountsScreen>() {
    init {
        assertIfExternalAccountWebViewIsDisplayed()
    }

    private fun assertIfExternalAccountWebViewIsDisplayed() {
        waitForView(R.id.external_account_parent, 10, TimeUnit.SECONDS)
    }

    fun clickOnFinancialInstitutionSearchField() {
        val inputFieldClick = GeneralClickAction(
            Tap.SINGLE,
            { view ->
                val screenPos = IntArray(2)
                view.getLocationOnScreen(screenPos)
                val x = screenPos[0] + view.width * 0.5f
                val y = screenPos[1] + view.height * 0.1f // adjust if needed
                floatArrayOf(x, y)
            },
            Press.FINGER,
            InputDevice.SOURCE_TOUCHSCREEN,
            MotionEvent.BUTTON_PRIMARY
        )

        onView(withId(R.id.external_account_web_view))
            .perform(inputFieldClick)
    }

    fun enterFinancialInstitutionName( text: String) {
        val js = """
            (function() {
                var input = document.getElementById("searchInputField");
                if (!input) return;
                input.focus();
                
                var nativeInputValueSetter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, "value").set;
                nativeInputValueSetter.call(input, "$text");
                
                input.dispatchEvent(new Event('input', { bubbles: true }));
            })();
        """.trimIndent()

        onWebView(withId(R.id.external_account_web_view))
            .forceJavascriptEnabled()
            .perform(script(js))
    }

    fun enterUserName(username: String) {
        waitForWebViewElement("//button[text()='Login']")
        typeFieldByIdOnWebView("LOGIN", username)
    }

    fun enterPassword(password: String) {
        typeFieldByIdOnWebView("PASSWORD", password)
    }

    fun typeFieldByIdOnWebView(inputId: String, text: String) {
        val js = """
            (function() {
                var input = document.getElementsByName("$inputId");
                if (!input) return;
                input[0].focus();
                
                var nativeInputValueSetter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, "value").set;
                nativeInputValueSetter.call(input[0], "$text");
                
                input[0].dispatchEvent(new Event('input', { bubbles: true }));
            })();
        """.trimIndent()

        onWebView(withId(R.id.external_account_web_view))
            .forceJavascriptEnabled()
            .perform(script(js))
    }

    fun tapOnFinancialInstitution(title: String) {
        waitForWebViewElement("//p[@class='has-text-weight-bold' and text()='Dag Site']")
        onWebView(withId(R.id.external_account_web_view))
            .forceJavascriptEnabled()
            .withElement(findElement(Locator.XPATH, "//p[@class='has-text-weight-bold' and text()='Dag Site']"))
            .check(webMatches(getText(), containsString(title)))
            .perform(webClick())
    }

    fun tapOnLoginButton() {
        onWebView(withId(R.id.external_account_web_view))
            .forceJavascriptEnabled()
            .withElement(findElement(Locator.XPATH, "//button[text()='Login']"))
            .perform(webClick())
    }

    fun tapOnContinueButton() {
        onWebView(withId(R.id.external_account_web_view))
            .forceJavascriptEnabled()
            .withElement(findElement(Locator.XPATH, "//button[text()='Continue']"))
            .perform(webClick())
    }

    fun tapOnConfirmAndContinueButton() {
        try {
            onWebView(withId(R.id.external_account_web_view))
                .forceJavascriptEnabled()
                .withElement(findElement(Locator.XPATH, "//button[text()='Confirm & Continue']"))
                .perform(webClick())
        } catch (_: Exception) {
        }
    }

    fun selectAccountByName(accountName: String) {
        waitForWebViewElement("//button[text()='Continue']")
        try {
            onWebView(withId(R.id.external_account_web_view))
                .forceJavascriptEnabled()
                .withElement(
                    findElement(
                        Locator.XPATH,
                        "//input[@type='checkbox' and @value='$accountName' and not(@checked)]"
                    )
                )
                .perform(webClick())

            Thread.sleep(1000)
        } catch (_: Exception) {
        }
    }

    fun deselectAccountByNameIfSelected(accountName: String) {
        waitForWebViewElement("//button[text()='Continue']")
        try {
            onWebView(withId(R.id.external_account_web_view))
                .forceJavascriptEnabled()
                .withElement(
                    findElement(
                        Locator.XPATH,
                        "//input[@type='checkbox' and @value='$accountName' and @checked]"
                    )
                )
                .perform(webClick())

            Thread.sleep(1000)
        } catch (_: Exception) {
        }
    }

    fun assertFinancialInstitutionWebViewLoaded() {
        onWebView(withId(R.id.external_account_web_view))
            .forceJavascriptEnabled()
            .check(webMatches(
                script("return document.readyState"){ it?.value },
                equalTo("complete")
            ))
    }

    private fun waitForWebViewElement(xpath: String, timeoutMs: Long = 20000L) {
        val startTime = System.currentTimeMillis()
        while (System.currentTimeMillis() - startTime < timeoutMs) {
            try {
                onWebView(withId(R.id.external_account_web_view))
                    .forceJavascriptEnabled()
                    .withElement(findElement(Locator.XPATH, xpath))
                    .check(webMatches(getText(), notNullValue(String::class.java)))
                return  // Found the element
            } catch (_: Exception) {
            }
        }

        throw AssertionError("Element '$xpath' not found within $timeoutMs ms")
    }
}