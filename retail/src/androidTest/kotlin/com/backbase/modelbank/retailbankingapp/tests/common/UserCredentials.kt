package com.backbase.modelbank.retailbankingapp.tests.common

data class UserCredentials(
    val username: String,
    val usernameAffluent: String,
    val usernameYoung: String,
    val usernameFamily: String,
    val usernameFamilyForAccountsAndTransactions: String,
    val usernameSuper: String,
    val familyChildName: String,
    val password: String,
    val passcode: String,
    val passcodeLength: Int
)