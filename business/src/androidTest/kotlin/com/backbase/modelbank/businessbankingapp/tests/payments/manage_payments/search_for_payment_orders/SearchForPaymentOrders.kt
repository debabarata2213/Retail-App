package com.backbase.modelbank.businessbankingapp.tests.payments.manage_payments.search_for_payment_orders

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.managepayments.ErrorStateScreen
import com.backbase.android.uitest.screen.managepayments.PaymentsFilterScreen
import com.backbase.android.uitest.screen.managepayments.PaymentsListScreen
import com.backbase.android.uitest.screen.managepayments.PaymentsSearchScreen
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
    subfeature = "Search for payment orders"
)
class SearchForPaymentOrders: BaseTest() {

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
    fun searchForExistingPaymentOrder() = run {
        step("Search for payment with valid phrase") {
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
                clickSearchBar()
            }
            PaymentsSearchScreen {
                searchWithKeyword("Checking")
                hasTransfersNumberBiggerThan(1)
                clearSearchPhrase()
                searchWithKeyword("___")
                hasTransfersNumberBiggerThan(1)
            }
        }
    }

    @Test
    fun searchForNonExistingPaymentOrder() = run {
        step("Search list with invalid phrase") {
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
                clickSearchBar()
            }
            PaymentsSearchScreen {
                searchWithKeyword("rand=xyz")
            }
            ErrorStateScreen {
                hasTitle("No results to show")
            }
        }
    }
}