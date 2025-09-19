package com.backbase.android.uitest.screen.account_and_transactions

object AccountsData {
    var accountName = ""
    var firstTransactionTitle = ""
    var firstTransactionAmount = ""
    var currentTransactionCategory = ""
    var newTransactionCategory = ""
    var runningBalance = ""
    var accountNumberFromClipboard = ""
    const val testAccountName = "Account Test"
    const val testFilteredStatementType = "Monthly Statements"
    var editAccount = true
    var financialInstitutionName = "Dag Site"
    var financialInstitutionUsername = "BackbaseTest1.site16441.4"
    var financialInstitutionPassword = "site16441.4"
    var creditAccount: String = "Super CD Plus CREDIT x-2334"
    var checkingAccount: String = "TEST AF Checking CHECKING x-3xxx"
    var savingsAccount: String = "TEST AF Savings SAVINGS x-3xxx"
    val categories = listOf("Savings,","Gifts","Refunds/Adjustments","Advertising","Securities Trades")
}

fun getRandomCategory(category: String) : String{
    return AccountsData.categories.filter { it != category }.random()
}