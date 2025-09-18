/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.android.uitest.screen

import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import kotlin.random.Random


class TestData {
    private val digitsPool = '0'..'9'
    private val charPool: List<Char> = ('a'..'z') + ('A'..'Z') + digitsPool
    var randomString: String = List(20) { charPool.random() }.joinToString("")
    var randomFloatText: String = String.format("%.2f", 0 + Random.nextFloat())

    fun randomString(length: Int): String {
        return List(length) { charPool.random() }.joinToString("")
    }

    fun getUniqueBatchName(): String {
        return OffsetDateTime
            .now()
            .format(DateTimeFormatter.ofPattern("yy-MM-dd_HH:mm:ssSSS"))
            .toString()
    }

    fun getRandomEmailAddress(): String {
        return "${randomString(15)}@test.test"
    }

    fun getRandomPhoneNumber(length: Int = 6): String {
        return "+31" + List(length) { digitsPool.random() }.joinToString("")
    }

    companion object {
        const val ACCOUNT_NAME_1 = "Teddy"
        const val ACCOUNT_NAME_2 = "Alicia"
        const val STATEMENT_TYPE = "Others"
        const val TEST_MESSAGE_SUBJECT = "Test subject"
        const val TEST_MESSAGE_BODY = "Test body message"
        const val PAYMENT_DESCRIPTION = "Automated"
        const val EUR_CURRENCY = "EUR"
        const val USD_CURRENCY = "USD"
        const val REJECTION_REASON = "Rejection Reason"
        const val DEFAULT_TEST_EMAIL_ADDRESS = "testEmail@test.test"
        const val EMAIL_ADDRESS_TYPE = "Work"
        const val SECOND_EMAIL_ADDRESS_TYPE = "Personal"
        const val PHONE_NUMBER_TYPE = "Work"
        const val SECOND_PHONE_NUMBER_TYPE = "Home"
        const val THIRD_PHONE_NUMBER_TYPE = "Cell phone"
        const val APPROVAL_SUCCESS = "Transfer approved"
        const val REJECTION_SUCCESS = "Transfer rejected"
        const val TRANSFER_REJECTION_REASON = "Incorrect Beneficiary"
        const val INTERNATIONAL_PAYMENT_OPTION = "International (Standard)"
        const val TO_ACCOUNT_SEARCH_PHRASE = "Checking"
        const val ACCOUNT_NAME_TO_SELECT = "Checking"
        const val BENEFICIARY_SEARCH_PHRASE = "Betty R. Kay"
        const val BULK_APPROVAL_SUCCESS = "transfers approved"
        const val Deposit_AMOUNT = "10"
        const val Deposit_AMOUNT_Max = "12000"

        const val ACCOUNT_NAME_WIZARD = "Auto_Test_Wizard_Intl"
        const val SWIFT_CODE = "CITIUS33"
        const val COUNTRY_CODE_US = "US"
        const val IBAN_SEARCH_KEYWORD = "hihi"

        const val ACCOUNT_NAME_DOMESTIC_WIRE = "Auto_Test_Domestic_Wire"
        const val ACCOUNT_NAME_FOREIGN_WIRE = "Auto_Test_Foreign_Wire"
        const val ACCOUNT_NUMBER = "112419494256" //Greenwich address
        const val ROUTING_NUMBER = "121000358"

        /*
        CONTACTS
        */
        const val IBAN = "NL19BCKB7102518102"
        const val IBAN_PAYMENT_VALIDATION = "NL19 BCKB 7102 5181 02"
        const val BRANCH_CODE = "066007720"
        const val ACCOUNT_NUMBER_UPDATED = "494820204857" //Wells Fargo address
        const val BIC_UPDATED = "WFBIUS6S" //Wells Fargo address
        const val BANK_COUNTRY = "United States"
        const val BANK_ADDRESS_RETRIEVED_US =
            "388 Greenwich Street, Citibank N.A., New York, New York, US, 10013, New York, NY, United States"
        const val BANK_ADDRESS_RETRIEVED_UPDATED_US =
            "420 Montgomery Street, Wells Fargo Bank, N.A., San Francisco, California, US, 94104, San Francisco, CA, United States"

        const val SWIFT_CODE_US = "CITIUS33"
        const val COUNTRY_CODE_NL = "NL"
        const val SWIFT_CODE_NL = "BINGNL2A"
        //=================================================================

    }

    enum class User {
        DUAL_APPROVAL_USER_2_UN,
        DUAL_APPROVAL_USER_2_USA,
        ZERO_APPROVAL_USER_UN,
        DUAL_APPROVAL_USER_1_UN,
        ADMIN_USER_UN,
        CARDS_USER_USA
    }

    data object CardType {
        const val DEBIT = "debit"
        const val CREDIT = "credit"
    }

    data object CardStatus {
        const val ACTIVE = "active"
        const val INACTIVE = "inactive"
        const val BLOCKED = "blocked"
        const val CANCELLED = "cancelled"
        const val LOCKED = "locked"
    }

    data object CardProduct {
        const val MULTI_USE: String = "Multi-use virtual"
        const val SINGLE_USE: String = "Single-use virtual"
        const val STANDARD: String = "Backbase Standard"
        const val GREEN: String = "Backbase Green"
        const val GOLD: String = "Backbase Gold"
        const val JUNIOR: String = "Backbase Under 18s"
    }

    data object CardInfo {
        const val PIN = "1234"
        const val CVV = "123"
        const val MASTERCARD = "mastercard"
        const val VIRTUAL = "Virtual"
    }
}