package com.backbase.android.uitest.screen.approvals.formatter

/**
 * Strips currency code or symbol from transfer amount value.
 * Example: @param rawValue = "USD 10.009,89". Result would be "10.009,89".
 * The specified pattern matches values:
 *  - symbols. E.g.: ¥, £, $
 *  - ISO 4217 currency codes. E.g.: JPY, GBP, USD
 *  - abbreviated codes. E.g.: aud$, gbp£, US$
 */
object AmountWithCurrencyFormatter {

    private val regex = Regex("[a-zA-Z]+|\\p{Sc}")

    fun stripCurrencyFromAmount(rawValue: String): String {
        val value = regex.replace(rawValue.trim(), "")
        return value.trim()
    }
}
