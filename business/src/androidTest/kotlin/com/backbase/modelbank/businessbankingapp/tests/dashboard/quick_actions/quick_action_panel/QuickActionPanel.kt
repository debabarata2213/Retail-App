package com.backbase.modelbank.businessbankingapp.tests.dashboard.quick_actions.quick_action_panel

import com.backbase.android.business.journey.omnipayments.R
import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.TestData.User
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.PASSCODE
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.dashboard.DashboardScreen.validateQuickActionIsDoesNotExist
import com.backbase.android.uitest.screen.dashboard.DashboardScreen.validateTransferQuickActionIsDoesNotExist
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.android.uitest.screen.omnipayments.InitiatePaymentDetailsScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentOptionScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentResultScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentReviewScreen
import com.backbase.android.uitest.screen.omnipayments.PaymentScreen
import com.backbase.android.uitest.screen.omnipayments.SubmitAndApprovePaymentDialog
import com.backbase.android.uitest.screen.omnipayments.model.PaymentTypeEnum
import com.backbase.android.uitest.screen.omnipayments.payeeDetailsScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Test

@Tag("Dashboard")
@TestMapping(
    journey = "Dashboard",
    feature = "Quick actions",
    subfeature = "Quick action panel"
)
class QuickActionPanel : BaseTest() {

    val paymentAmount = TestData().randomFloatText

    @Test
    fun userCanUseNewTransferQuickAction() = run {
        var isQuickActionAvailable = false
        step("Authorize user") {
            authorize()
        }
        step("Check if Transfer available in Quick Action") {
            DashboardScreen {
                isQuickActionAvailable = validateQuickActionIsAvailable("Transfer")
            }
        }
        if (isQuickActionAvailable) {
            step("Validate new transfer quick action") {
                DashboardScreen {
                    validateDashboardScreenIsDisplayed()
                    validateQuickActionIsDisplayed()
                    tapOnQuickActionNewPayment()
                }
            }
            step("Click payment wizard and choose accounts") {
                PaymentScreen {
                    choosePaymentType(PaymentTypeEnum.PAYMENT_WIZARD)
                    clickAccountWithIndex(
                        getSufficientAccountIndexWithSpecificCurrency(
                            paymentAmount,
                            TestData.EUR_CURRENCY
                        )
                    )
                    clickNewBeneficiaryButton()
                }
            }
            step("Input new beneficiary details") {
                payeeDetailsScreen {
                    fillNewBeneficiaryDetails(
                        TestData.COUNTRY_CODE_NL,
                        TestData.ACCOUNT_NAME_FOREIGN_WIRE,
                        TestData.IBAN,
                        null,
                        null,
                        null
                    )
                    tapContinue()
                }
            }
            step("Fill payment details") {
                InitiatePaymentDetailsScreen {
                    fillAmount(paymentAmount)
                    clickContinueButton()
                }
                PaymentOptionScreen {
                    firstToggleHasText("SEPA")
                    clickContinueButton()
                }
                PaymentReviewScreen {
                    clickContinue()
                }
                SubmitAndApprovePaymentDialog {
                    clickSubmit()
                }
                identityPasscodeScreen {
                    enterPasscodeScreenOptional(PASSCODE)
                }
            }
            step("Validate payment is submitted") {
                PaymentResultScreen {
                    hasTitle(R.string.business_omnipayments_result_screen_payment_successful_title)
                    clickDoneButton()
                }
            }
        } else {
            step("Transfer Quick Action is not available, verifying absence") {
                validateTransferQuickActionIsDoesNotExist()
            }
        }

    }

    @Test
    fun userCanUseDepositCheckQuickAction() = run {
        var isQuickActionAvailable = false
        step("Authorize user") {
            authorize(User.DUAL_APPROVAL_USER_2_USA)
        }
        step("Check if deposit check available in Quick Action") {
            DashboardScreen {
                isQuickActionAvailable = validateQuickActionIsAvailable("Deposit Check")
            }
        }
        if (isQuickActionAvailable) {
            step("Validate deposit check quick action") {
                DashboardScreen {
                    validateDashboardScreenIsDisplayed()
                    validateQuickActionIsDisplayed()
                    tapOnQuickActionDepositCheck()
                    flakySafely(30000) {
                        validateDepositCheckScreenIsDisplayed()
                    }
                }
            }
        } else {
            step("Quick Action deposit check is not available, verifying absence") {
                validateQuickActionIsDoesNotExist()
            }
        }

    }
}