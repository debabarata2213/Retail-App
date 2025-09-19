package com.backbase.android.uitest.screen.identity

import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.view.forEach
import androidx.test.espresso.DataInteraction
import androidx.test.espresso.UiController
import androidx.test.espresso.ViewAction
import androidx.test.espresso.matcher.ViewMatchers
import io.github.kakaocup.kakao.common.actions.BaseActions
import io.github.kakaocup.kakao.common.builders.ViewBuilder
import io.github.kakaocup.kakao.common.views.KBaseView
import org.hamcrest.Matcher
import org.hamcrest.Matchers

interface KPassCodeKeyboardActions : BaseActions {

    fun enterPasscode(passcode: CharSequence) {
        view.perform(
            object : ViewAction {
                override fun getConstraints(): Matcher<View> =
                    Matchers.allOf(
                        ViewMatchers.isAssignableFrom(ViewGroup::class.java),
                        ViewMatchers.isDisplayed()
                    )

                override fun getDescription(): String =
                    "typing passcode <$passcode> on PasscodeKeyboard"

                override fun perform(uiController: UiController, view: View) {
                    view as ViewGroup
                    passcode.forEach { digit ->
                        view.forEach { child ->
                            if (child is TextView && child.text == digit.toString())
                                child.performClick()
                        }
                    }
                }
            }
        )
    }
}

class KPassCodeKeyboard : KBaseView<KPassCodeKeyboard>, KPassCodeKeyboardActions {
    constructor(function: ViewBuilder.() -> Unit) : super(function)
    constructor(parent: Matcher<View>, function: ViewBuilder.() -> Unit) : super(parent, function)
    constructor(parent: DataInteraction, function: ViewBuilder.() -> Unit) : super(parent, function)
}