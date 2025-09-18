package com.backbase.modelbank.businessbankingapp.tests.payments.manage_payments.filter_payment_orders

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
import java.time.LocalDate.now

@Tag("Payments")
@TestMapping(
    journey = "Payments",
    feature = "Manage Payments",
    subfeature = "Filter payment orders"
)
class FilterPaymentOrders: BaseTest() {

    private val today = now()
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
    fun filterPaymentOrders() = run {
        step("Filter list to find just added payment") {
            PaymentsListScreen {
                clickFilter()
            }
            PaymentsFilterScreen {
                setDateFrom(today)
                setDateTo(today)
                setAmountMin(amount)
                setAmountMax(amount)
                setStatus(FilterStatus.ENTERED)
                clickShowResults()
            }
            PaymentsListScreen {
                hasTransfersNumber(1)
                clickFilter()
            }
            PaymentsFilterScreen {
                clickResetMenuItem()
                clickShowResults()
            }
            PaymentsListScreen {
                hasTransfersNumberBiggerThan(1)
            }
        }
    }
}