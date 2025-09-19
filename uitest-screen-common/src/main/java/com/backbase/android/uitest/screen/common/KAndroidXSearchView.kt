package com.backbase.android.uitest.screen.common

import android.view.View
import androidx.appcompat.widget.SearchView
import androidx.test.espresso.DataInteraction
import androidx.test.espresso.UiController
import androidx.test.espresso.ViewAction
import androidx.test.espresso.matcher.ViewMatchers.isAssignableFrom
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import io.github.kakaocup.kakao.common.actions.BaseActions
import io.github.kakaocup.kakao.common.builders.ViewBuilder
import io.github.kakaocup.kakao.common.views.KBaseView
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.Matcher

interface KAndroidXSearchViewActions : BaseActions {
    fun typeQuery(address: String) {
        view.perform(object : ViewAction {
            override fun getConstraints(): Matcher<View> =
                allOf(isDisplayed(), isAssignableFrom(SearchView::class.java))

            override fun getDescription(): String {
                return "type search query $address"
            }

            override fun perform(uiController: UiController?, view: View) {
                (view as SearchView).setQuery(address, false)
            }
        })
    }
}

class KAndroidXSearchView : KBaseView<KAndroidXSearchView>, KAndroidXSearchViewActions {
    constructor(function: ViewBuilder.() -> Unit) : super(function)
    constructor(parent: Matcher<View>, function: ViewBuilder.() -> Unit) : super(parent, function)
    constructor(parent: DataInteraction, function: ViewBuilder.() -> Unit) : super(parent, function)
}
