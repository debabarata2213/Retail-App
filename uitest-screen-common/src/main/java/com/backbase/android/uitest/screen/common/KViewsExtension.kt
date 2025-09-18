package com.backbase.android.uitest.screen.common

import io.github.kakaocup.kakao.common.assertions.BaseAssertions

object KViewsExtension {
    fun <K : BaseAssertions> K.checkCondition(condition: K.() -> Unit) = checkBooleanCondition { condition() }
    fun checkBooleanCondition(condition: () -> Unit): Boolean {
        try {
            condition()
            return true
        } catch (_: Throwable) {
            return false
        }
    }
}