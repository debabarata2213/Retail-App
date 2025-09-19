package com.backbase.modelbank.businessbankingapp.tests.context_selection.switch_context_after_logged_in

import com.backbase.android.retail.journey.more.R
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.BORY_COFFEE_SA
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.BORY_SALARY_SERVICES_SA
import com.backbase.android.uitest.screen.moremenu.moreMenuScreen
import com.backbase.android.uitest.screen.service_agreements.ServiceAgreementSelectorScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Context Selection")
@TestMapping(
    journey = "Context Selection",
    feature = "Switch Context",
    subfeature = "Switch context after logged in"
)
class SwitchContextAfterLoggedIn: BaseTest() {

    @Before
    fun setup() = run {
        step("Authorize user") {
            authorize()
        }
    }

    @Test
    fun switchContextAfterLoggedIn() = run {
        step("Click user avatar and switch workspace") {
            HeaderTab {
                tapOnAvatar()
            }
            moreMenuScreen {
                validateServiceAgreementSelected(BORY_COFFEE_SA)
            }
            moreMenuScreen {
                openWorkSpaceSwitcher(R.id.workspaceSwitcher)
            }
            ServiceAgreementSelectorScreen {
                selectOrWaitForServiceAgreementSelection(BORY_SALARY_SERVICES_SA)
            }
        }
        step("Validate user workspace") {
            HeaderTab {
                tapOnAvatar()
            }
            moreMenuScreen {
                validateServiceAgreementSelected(BORY_SALARY_SERVICES_SA)
            }
        }
    }

}