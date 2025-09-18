package com.backbase.android.app.workspaces

import com.backbase.android.business.journey.workspaces.config.WorkspacesJourneyConfiguration
import com.backbase.android.business.journey.workspaces.navigation.WorkspaceSelectorRouting
import com.backbase.android.business.journey.workspaces.navigation.WorkspaceSwitcherRouting
import com.backbase.android.business.journey.workspaces.usecase.WorkspacesUseCase
import io.mockk.mockk
import io.mockk.mockkClass
import org.junit.Rule
import org.junit.Test
import org.koin.core.component.get
import org.koin.dsl.koinApplication
import org.koin.dsl.module
import org.koin.test.AutoCloseKoinTest
import org.koin.test.KoinTestRule
import org.koin.test.check.checkModules
import org.koin.test.mock.MockProviderRule

class WorkspacesModuleKtTest : AutoCloseKoinTest() {

    @get:Rule
    val mockProvider = MockProviderRule.create { clazz ->
        mockkClass(clazz)
    }

    @get:Rule
    val koinTestRule = KoinTestRule.create {
        modules(
            module {
                workspacesModule {
                    configuration = { mockk<WorkspacesJourneyConfiguration>() }
                    workspaceSelectorRouting = { mockk<WorkspaceSelectorRouting>() }
                    workspaceSwitcherRouting = { mockk<WorkspaceSwitcherRouting>() }
                    workspacesUseCase = { mockk<WorkspacesUseCase>() }
                }
            }
        )
    }

    @Test
    fun `verify workspacesModule configuration`() {
        koinApplication {
            checkModules()
        }
    }

    @Test
    fun `check dependencies are available`() {
        get<WorkspacesJourneyConfiguration>()
        get<WorkspaceSelectorRouting>()
        get<WorkspaceSwitcherRouting>()
        get<WorkspacesUseCase>()
    }
}
