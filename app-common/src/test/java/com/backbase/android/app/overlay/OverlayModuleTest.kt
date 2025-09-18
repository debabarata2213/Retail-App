package com.backbase.android.app.overlay

import org.junit.Rule
import org.junit.Test
import org.koin.dsl.koinApplication
import org.koin.test.AutoCloseKoinTest
import org.koin.test.KoinTestRule
import org.koin.test.check.checkModules

internal class OverlayModuleTest : AutoCloseKoinTest() {

    @get:Rule
    val koinTestRule = KoinTestRule.create()

    @Test
    fun `verify overlayModule configuration`() {
        koinApplication {
            checkModules()
        }
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }
}