package com.backbase.android.uitest.screen.common

import android.view.View
import androidx.test.espresso.DataInteraction
import io.github.kakaocup.kakao.common.builders.ViewBuilder
import io.github.kakaocup.kakao.common.views.KBaseView
import io.github.kakaocup.kakao.text.TextViewActions
import io.github.kakaocup.kakao.text.TextViewAssertions
import org.hamcrest.Matcher

/**
 * Created by Backbase RnD BV on 21/05/2025.
 */
class KBackbaseButton : KBaseView<KBackbaseButton>, TextViewActions, TextViewAssertions, BackbaseButtonAssertions {
    constructor(function: ViewBuilder.() -> Unit) : super(function)
    constructor(parent: Matcher<View>, function: ViewBuilder.() -> Unit) : super(parent, function)
    constructor(parent: DataInteraction, function: ViewBuilder.() -> Unit) : super(parent, function)
}