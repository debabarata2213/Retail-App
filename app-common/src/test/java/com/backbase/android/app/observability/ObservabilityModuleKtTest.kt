package com.backbase.android.app.observability

import com.backbase.android.observability.Tracker
import org.junit.Rule
import org.junit.Test
import org.koin.core.component.get
import org.koin.dsl.koinApplication
import org.koin.test.AutoCloseKoinTest
import org.koin.test.KoinTestRule
import org.koin.test.check.checkModules

class ObservabilityModuleKtTest : AutoCloseKoinTest() {

    @get:Rule
    val koinTestRule = KoinTestRule.create {
        modules(
            observabilityModule()
        )
    }

    @Test
    fun `verify observabilityModule configuration`() {
        koinApplication {
            checkModules()
        }
    }

    @Test
    fun `check dependencies are available`() {
        get<Tracker>()
    }

}