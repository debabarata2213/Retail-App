package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.common.DebitCardItem
import com.backbase.android.retail.journey.payments.model.Balance
import com.backbase.android.retail.journey.payments.model.IdentificationType
import java.math.BigDecimal

object TestObjects {
    const val ID = "id-1"
    const val NAME = "name-1"
    const val DISPLAY_NAME = "display-name-1"
    const val CURRENCY = "USD"
    const val PRODUCT_TYPE_NAME = "product-type-name-1"
    val IDENTIFICATION_TYPES = listOf(IdentificationType.ProductNumber(ID))

    const val AVAILABLE_BALANCE_STR = "10.00"
    const val BOOKED_BALANCE_STR = "20.00"
    const val CREDIT_LIMIT_STR = "30.00"
    val AVAILABLE_FUNDS = Balance(BigDecimal.ONE, BigDecimal.ONE, BigDecimal.ONE)

    val DEBIT_CARD_ITEMS = setOf(DebitCardItem {})
}
