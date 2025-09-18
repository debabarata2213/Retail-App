package com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared

import android.content.Context
import com.backbase.android.business.journey.omnipayments.configuration.AccountListUiDataMapper.BalanceViewData
import com.backbase.android.business.journey.omnipayments.model.OmniPayment
import com.backbase.android.business.journey.omnipayments.model.PaymentAccount
import com.backbase.android.business.journey.omnipayments.model.ViewMargin
import com.backbase.android.business.journey.omnipayments.model.paymentoption.Schedule
import com.backbase.android.business.journey.omnipayments.model.usecase.ProductSummary
import com.backbase.android.business.journey.omnipayments.validation.ValidationResult
import com.backbase.android.business.journey.omnipayments.view.util.DateFormatter
import com.backbase.android.design.amount.AmountFormat
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.insufficientFunds
import java.math.BigDecimal
import java.math.RoundingMode
import java.time.LocalDate
import java.util.Locale

internal object PaymentTypesUtils {

    /**
     * whether to show currency as iso format or not
     */
    val enableIsoFormat: Boolean = true

    /**
     * configuration to abbreviate the amount on certain threshold
     */
    val shouldAbbreviate: (amount: BigDecimal) -> Boolean = { _ -> true }

    fun LocalDate.isToday(): Boolean = this == LocalDate.now()

    fun Context.getSystemLocale(): Locale = try {
        resources.configuration.let {
            it.locales[0]
        }
    } catch (e: Exception) {
        Locale.getDefault()
    }

    var OmniPayment.isOwnAccount : Boolean?
        get() = anyAdditions["isOwnAccount"] as? Boolean
        set(value) {
            require(value is Boolean)
            anyAdditions["isOwnAccount"] = value
        }

    val PaymentAccount.isOwnAccount: Boolean
        get() = contactName.isBlank() && accountType.isNotBlank()

    fun getInitials(name: String?): String {
        if (name.isNullOrBlank()) return ""

        return name.trim().split(" ")
            .filter(String::isNotBlank)
            .joinToString(separator = "") { it.first().toString().trim() }
            .take(2)
    }

    fun insufficientFundsValidator(omniPayment: OmniPayment) : (BigDecimal) -> ValidationResult = { value ->
        insufficientFunds(value, omniPayment)
    }

    fun getAmountInOwnCurrency(
        amount : BigDecimal,
        exchangeRate : BigDecimal,
        isSameCurrency : Boolean) : BigDecimal {
        if(isSameCurrency || exchangeRate == BigDecimal.ZERO) {
            return amount
        }

        return amount.divide(exchangeRate, 2, RoundingMode.HALF_UP)
    }

    fun formatAccountAmount(
        context : Context,
        amount : BigDecimal,
        currency: String?,
        enableIsoFormat: Boolean = this.enableIsoFormat
    ) : String {
        val amountFormat = AmountFormat().apply {
            this.enableIsoFormat = enableIsoFormat
            locale = context.getSystemLocale()
            currencyCode = currency
        }

        return amountFormat.format(amount)
    }

    fun defaultSchedule() = Schedule {
        transferFrequency = Schedule.TransferFrequency.ONCE
        on = 1
        startDate = DateFormatter.getBankLocaleDate()
        every = Schedule.Every._1
    }

    private val KEY_INITIAL_CURRENCY = "KEY_INITIAL_CURRENCY"

    fun saveTransferToAccountInitialCurrency(omniPayment: OmniPayment) {
        val initialCurrencyCode = omniPayment.toAccount.currencyCode
        if(initialCurrencyCode.isNullOrEmpty()) {
            omniPayment.additions.remove(KEY_INITIAL_CURRENCY)
        } else {
            omniPayment.additions[KEY_INITIAL_CURRENCY] = initialCurrencyCode
        }
    }

    fun clearPaymentDetailsData(omniPayment: OmniPayment) {
        omniPayment.amount = BigDecimal.ZERO
        omniPayment.exchangeRate = BigDecimal.ZERO
        omniPayment.toAccount.currencyCode = omniPayment.additions[KEY_INITIAL_CURRENCY]

        omniPayment.schedule = defaultSchedule()

        omniPayment.description = ""
    }

    fun clearPaymentTypeData(omniPayment: OmniPayment) {
        omniPayment.paymentType = null
        omniPayment.instructionPriority = null

        omniPayment.deliveryOption = ""
        omniPayment.priority = null
        omniPayment.transferFee = BigDecimal.ZERO
        omniPayment.transferFeeCurrencyCode = null
        omniPayment.chargeBearer = ""
    }

    fun clearPaymentRoutingData(omniPayment: OmniPayment) {
        omniPayment.purposeOfPaymentOmniPaymentStructured = null
        omniPayment.messageToBank = ""
        omniPayment.correspondentBank = null
        omniPayment.intermediaryBank = null
    }

    fun getBalanceViewDataNoLabel(context: Context, balance : BigDecimal?, currency : String?) : BalanceViewData? {
        return balance?.let {
            BalanceViewData(
                balanceValue = formatAccountAmount(context, it, currency))
        }
    }

    fun getBalanceViewData(context: Context, label : String?, balance: BigDecimal?, currency: String?) : BalanceViewData? {
        return balance?.let {
            BalanceViewData(
                balanceLabel = label,
                balanceValue = formatAccountAmount(context, it, currency)
            )
        }
    }

    fun getAvailableBalanceViewData(context: Context, productSummary: ProductSummary) =
        getBalanceViewData(context, "Available", productSummary.availableBalance, productSummary.currency)

    fun getBookedBalanceViewData(context: Context, productSummary: ProductSummary) =
        getBalanceViewData(context, "Balance", productSummary.bookedBalance, productSummary.currency)

    fun getAvailableBalance(account : ProductSummary) : List<BigDecimal?> {
        val balancesList = mutableListOf<BigDecimal?>()

        balancesList.add(account.availableBalance)

        return balancesList
    }

    fun getBothBalances(account : ProductSummary) : List<BigDecimal?> {
        val balancesList = mutableListOf<BigDecimal?>()

        balancesList.add(account.availableBalance)
        balancesList.add(account.bookedBalance)

        return balancesList
    }

    fun ViewMargin.toPx(context: Context): ViewMargin {
        val density: Float = context.resources.displayMetrics.density
        return ViewMargin(
            (left * density).toInt(),
            (top * density).toInt(),
            (right * density).toInt(),
            (bottom * density).toInt()
        )
    }

}