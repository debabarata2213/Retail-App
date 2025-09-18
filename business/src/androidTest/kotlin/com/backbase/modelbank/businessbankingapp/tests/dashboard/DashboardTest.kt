package com.backbase.modelbank.businessbankingapp.tests.dashboard

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.TestData.User.DUAL_APPROVAL_USER_2_UN
import com.backbase.android.uitest.screen.TestData.User.ZERO_APPROVAL_USER_UN
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials
import com.backbase.android.uitest.screen.contacts_business.ContactAccountScreen
import com.backbase.android.uitest.screen.dashboard.DashboardPersonalisationScreen
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.dashboard.DashboardScreen.validateAddContactQuickActionIsDoesNotExist
import com.backbase.android.uitest.screen.moremenu.MoreMenuScreen
import com.backbase.android.uitest.screen.service_agreements.ServiceAgreementSelector
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Test


@Tag("Dashboard")
class DashboardTest : BaseTest() {

    private val randomString = "00" + TestData().randomString(8)
    fun setup(user: TestData.User) {
        authorize(user)
    }

    fun validateLatestTransactionIsNotDisplayed() = run {
        step("Login using valid credential") {
            setup(TestData.User.DUAL_APPROVAL_USER_2_UN)
        }
        step("Validate entitlement for second workspace") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
            }
            HeaderTab {
                tapOnAvatar()
            }
            MoreMenuScreen {
                tapOnSwitchWorkspace()
            }
            ServiceAgreementSelector {
                selectWorkspace(IdentityAuthenticationCredentials.BORY_SALARY_SERVICES_SA)
            }
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
                validateLatestTransactionDoesNotExist()
            }
        }
    }


    @Test
    fun validateQuickActionAddContactFlow() = run {
        val testData = TestData
        var isQuickActionAvailable = false
        step("Login using valid credential") {
            setup(ZERO_APPROVAL_USER_UN)
        }
        step("Check if Add contact available in Quick Action") {
            DashboardScreen {
                isQuickActionAvailable = validateQuickActionIsAvailable("Add contact")
            }
        }
        if (isQuickActionAvailable) {
            step("Validate add contact flow is working from quick action") {
                DashboardScreen {
                    validateDashboardScreenIsDisplayed()
                    flakySafely {
                        tapOnQuickActionAddContact()
                    }
                }
                ContactAccountScreen {
                    fillInCreateContactForm(
                        randomString,
                        randomString,
                        null,
                        testData.IBAN,
                        null,
                        null,
                        null
                    )
                    pressSubmitButton()
                    pressDoneButton()
                }
            }
        } else {
            step("Add contact Quick Action is not available, verifying absence") {
                validateAddContactQuickActionIsDoesNotExist()
            }
        }
    }

    @Test
    fun validateDashboardPersonalisationNavigation() = run {
        step("Login using valid credential") {
            setup(DUAL_APPROVAL_USER_2_UN)
        }
        step("Validate customize dashboard navigation") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
                tapOnCustomizeDashboard()
            }
            DashboardPersonalisationScreen {
                tapOnCustomizeDashboard()
                tapOnUpdateDashboard()
            }
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
            }
        }
    }

    @Test
    fun validateDashboardQuickActionPersonalisationNavigation() = run {
        step("Login using valid credential") {
            setup(DUAL_APPROVAL_USER_2_UN)
        }
        step("Validate customize quick action dashboard navigation") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
                tapOnCustomizeDashboard()
            }
            DashboardPersonalisationScreen {
                tapOnCustomizeDashboard()
                if (checkQuickActionCustomizationAvailable()) {
                    clickOnQuickActionTileCustomization()
                    if (checkUpdateQuickActionVisible()) {
                        tapOnUpdateQuickActionUpdate()
                        tapOnUpdateDashboard()
                    } else {
                        tapOnUpdateDashboard()
                    }
                } else {
                    tapOnUpdateDashboard()
                }
            }
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
            }

        }
    }
}
