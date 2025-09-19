package com.backbase.modelbank.retailbankingapp.journey.movemoney

import com.backbase.android.retail.journey.payments.PaymentJourneyConfiguration
import com.backbase.android.retail.journey.payments.PaymentJourneyScope
import com.backbase.android.retail.journey.payments.PaymentJourneyType
import com.backbase.android.retail.journey.payments.configuration.LoanAccountBalanceType
import com.backbase.android.retail.journey.payments.model.Balance
import com.backbase.android.retail.journey.payments.model.IdentificationType
import com.backbase.android.retail.journey.payments.model.PaymentParty
import com.backbase.android.retail.journey.payments.model.PaymentPartyRole
import com.backbase.android.retail.journey.payments.model.PaymentPartyType
import com.google.common.truth.Truth
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.koin.core.context.GlobalContext
import org.koin.core.context.loadKoinModules
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.test.KoinTest
import java.math.BigDecimal

/**
 * Created by Backbase RnD BV on 21/11/2024.
 */
class MoveMoneyDependenciesScopeTest : KoinTest {

    @Before
    fun setUp() {
        startKoin {
            loadKoinModules(moveMoneyModule(emptySet()))
        }
    }

    @After
    fun tearDown() {
        stopKoin()
    }

    @Test
    fun `loanAccountBalanceType given default loan advance config when balance config provider invoked then returns AvailableBalance`() {
        val scope = GlobalContext.get().createScope<PaymentJourneyScope>()
        val loanAdvancePaymentJourneyConfiguration =
            scope.get<PaymentJourneyConfiguration>(qualifier = PaymentJourneyType.LoanAdvance)
        val loanPaymentParty = PaymentParty(
            id = "my-loan-id-1",
            name = "LineOfCredit-US",
            identifications = listOf(IdentificationType.AccountNumber(identification = "some-account-number-123")),
            availableFunds = Balance(
                availableBalance = BigDecimal.TEN,
                remainingCredit = null,
                bookedBalance = null,
            ),
            paymentPartyType = PaymentPartyType.Loan,
            currencyCode = "USD",
        )
        val balanceConfig =
            loanAdvancePaymentJourneyConfiguration.paymentPartyBalanceConfiguration.invoke(
                PaymentPartyRole.Debitor,
                loanPaymentParty
            )
        Truth.assertThat(balanceConfig.loanAccountBalanceType)
            .isEqualTo(LoanAccountBalanceType.AvailableBalance())
    }

}
