package com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils

import androidx.annotation.StringRes
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils
import com.backbase.android.business.journey.omnipayments.model.OmniPayment
import com.backbase.android.business.journey.omnipayments.model.PaymentAccount
import com.backbase.android.business.journey.omnipayments.model.paymentoption.Schedule
import com.backbase.android.business.journey.omnipayments.validation.ValidationResult
import com.backbase.android.business.journey.omnipayments.view.util.DateFormatter
import com.backbase.deferredresources.DeferredText
import java.math.BigDecimal
import java.util.regex.Pattern

/**
 * Created by Backbase R&D B.V on 04/11/2020.
 * Validation functions
 */
internal fun buildValidationResult(validationResult: Boolean, errorMessage: DeferredText) =
    if (validationResult) ValidationResult.Valid
    else ValidationResult.Invalid(errorMessage)

internal fun isNotZero(value: BigDecimal): ValidationResult = buildValidationResult(
    value.compareTo(BigDecimal.ZERO) != 0,
    DeferredText.Resource(R.string.business_omnipayments_amount_empty_validation_error)
)

internal fun isAmountRequired(value: BigDecimal): ValidationResult = buildValidationResult(
    value.compareTo(BigDecimal.ZERO) != 0,
    DeferredText.Resource(R.string.business_omnipayments_amount_empty_validation_error)
)

internal fun deliveryOptionsNotEmpty(value: String): ValidationResult = buildValidationResult(
    value.isNotEmpty(),
    DeferredText.Resource(R.string.business_omnipayments_delivery_options_validation_error)
)

internal fun isNotEmpty(value: String): ValidationResult = buildValidationResult(
    value.isNotBlank(),
    DeferredText.Resource(R.string.business_omnipayments_beneficiary_empty_validation_error)
)

internal fun isValidIban(iban: String): ValidationResult = buildValidationResult(
    validateIban(iban),
    DeferredText.Resource(R.string.business_omnipayments_invalid_iban_validation_error)
)

internal fun validateIban(iban: String): Boolean {
    val pattern =
        Pattern.compile("^(?:(?:IT|SM)\\d{2}[A-Z]\\d{22}|CY\\d{2}[A-Z]\\d{23}|NL\\d{2}[A-Z]{4}\\d{10}|LV\\d{2}[A-Z]{4}\\d{13}|(?:BG|BH|GB|IE)\\d{2}[A-Z]{4}\\d{14}|GI\\d{2}[A-Z]{4}\\d{15}|RO\\d{2}[A-Z]{4}\\d{16}|KW\\d{2}[A-Z]{4}\\d{22}|MT\\d{2}[A-Z]{4}\\d{23}|NO\\d{13}|(?:DK|FI|GL|FO)\\d{16}|MK\\d{17}|(?:AT|EE|KZ|LU|XK)\\d{18}|(?:BA|HR|LI|CH|CR)\\d{19}|(?:GE|DE|LT|ME|RS)\\d{20}|IL\\d{21}|(?:AD|CZ|ES|MD|SA)\\d{22}|PT\\d{23}|(?:BE|IS)\\d{24}|(?:FR|MR|MC)\\d{25}|(?:AL|DO|LB|PL)\\d{26}|(?:AZ|HU)\\d{27}|(?:GR|MU)\\d{28})\$")

    // Remove spaces
    val matcher = pattern.matcher(iban.replace(" ", ""))
    if (matcher.matches()) {
        return true
    }
    return false
}

internal fun chargeBearerNotEmpty(value: String): ValidationResult = buildValidationResult(
    value.isNotEmpty(),
    DeferredText.Resource(R.string.business_omnipayments_charge_bearer_validation_error)
)

internal fun chargeBearerNotEmpty(value: String, @StringRes errorMessage: Int): ValidationResult =
    buildValidationResult(
        value.isNotEmpty(),
        DeferredText.Resource(errorMessage)
    )

internal fun countryNotEmpty(value: String): ValidationResult = buildValidationResult(
    value.isNotEmpty(),
    DeferredText.Resource(R.string.business_omnipayments_country_empty_validation_error)
)

internal fun insufficientFunds(value: BigDecimal, omniPayment: OmniPayment) : ValidationResult =
    insufficientFunds(value, omniPayment.fromAccount, omniPayment.toAccount,
        omniPayment.exchangeRate, omniPayment.schedule)

internal fun insufficientFunds(value : BigDecimal ,
                               fromAccount: PaymentAccount,
                               toAccount : PaymentAccount,
                               exchangeRate : BigDecimal,
                               schedule: Schedule) : ValidationResult = buildValidationResult(
    validateInsufficientFunds(value, fromAccount, toAccount, exchangeRate, schedule),
    DeferredText.Resource(R.string.business_omnipayments_amount_insufficient_funds_validation_error)
)

internal fun validateInsufficientFunds(value : BigDecimal ,
                                       fromAccount: PaymentAccount,
                                       toAccount : PaymentAccount,
                                       exchangeRate : BigDecimal,
                                       schedule: Schedule) : Boolean {
    //if exchange rate is unavailable skip the check
    if(exchangeRate == BigDecimal.ZERO) {
        return true
    }

    val isExecutionDateToday = schedule.startDate.isEqual(
        DateFormatter.getBankLocaleDate())

    //if execution date is future date, skip the check
    if(!isExecutionDateToday) {
        return true
    }

    //pick first configured balance to check against
    //if null aka unavailable skip the check
    val balanceToCheckAgainst = fromAccount.balances.firstOrNull { it != null } ?: return true

    //get amount with respect to different currency exchange rate if relevant
    val ratedValue = PaymentTypesUtils.getAmountInOwnCurrency(
        value, exchangeRate, fromAccount.currencyCode == toAccount.currencyCode)

    return ratedValue <= balanceToCheckAgainst
}