package com.backbase.modelbank.businessbankingapp.tests.payments.manage_payments.view_a_list_of_submitted_payment_orders

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.managepayments.PaymentsFilterScreen
import com.backbase.android.uitest.screen.managepayments.PaymentsListScreen
import com.backbase.android.uitest.screen.managepayments.model.FilterStatus
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub.openMoveMoneyHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.tests.payments.manage_payments.helpers.PaymentsProvider
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test
import java.math.BigDecimal

@Tag("Payments")
@TestMapping(
    journey = "Payments",
    feature = "Manage Payments",
    subfeature = "View a list of submitted payment orders"
)
class ViewAListOfSubmittedPaymentOrders: BaseTest() {
    private lateinit var paymentAmount: String
    private lateinit var amount : BigDecimal

    @Before
    fun addPayment() = run {
        paymentAmount = TestData().randomFloatText
        amount = BigDecimal(paymentAmount)

        step("Create a payment") {
            authorize()
            bottomHub {
                openMoveMoneyHub()
            }
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_payments)
            }
            PaymentsProvider().createPaymentWithAmount(paymentAmount)
        }
    }

    @Test
    fun viewAListOfSubmittedPaymentOrders() = run {
        step("View the list of submitted payment orders") {
            PaymentsListScreen {
                assertPaymentListScreenDisplayed()
                hasTransfersNumberBiggerThan(1)
                clickFilter()
            }
            PaymentsFilterScreen {
                setAmountMin(amount)
                setAmountMax(amount)
                setStatus(FilterStatus.ENTERED)
                clickShowResults()
            }
            PaymentsListScreen {
                hasTransfersNumberBiggerThan(1)
                hasLoadMoreButton()
            }
        }
    }
}