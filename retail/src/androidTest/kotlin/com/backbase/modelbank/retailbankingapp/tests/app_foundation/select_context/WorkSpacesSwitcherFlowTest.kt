package com.backbase.modelbank.retailbankingapp.tests.app_foundation.select_context

import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.moremenu.MoreMenuScreen
import com.backbase.android.uitest.screen.service_agreements.ServiceAgreementSelectorScreen
import org.junit.After
import org.junit.Ignore
import org.junit.Test

@Ignore("[PROMO-3424] Multiple service agreements cause error for Pockets and Transactions")
class WorkSpacesSwitcherFlowTest: BaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun givenMoreJourneyLaunched_whenUserTapsChooseProfile_thenShowSwitcherScreen() = run {
        MainBottomMenuScreen {
            openMoreMenu()
        }
        MoreMenuScreen {

        }
        ServiceAgreementSelectorScreen {
            isScreenDisplayed()
        }
    }

    @Test
    fun givenSwitcherLaunched_whenUserHasTapsWorkspace_thenWorkspaceUpdatesSuccessfully() = run {
        MainBottomMenuScreen {
            openMoreMenu()
        }
        MoreMenuScreen {

        }
        ServiceAgreementSelectorScreen {
            selectOrWaitForServiceAgreementSelection()
        }
        MainBottomMenuScreen {
            screenIsDisplayed()
        }
    }

}