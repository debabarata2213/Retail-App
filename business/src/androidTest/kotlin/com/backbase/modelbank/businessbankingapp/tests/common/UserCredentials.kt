package com.backbase.modelbank.businessbankingapp.tests.common

data class UserCredentials(
    val user: String,
    val details: UserDetails
)

data class UserDetails(
    val username: String,
    val password: String,
    val passcode: String,
    val serviceAgreement: String,
    val passcodeLength: Int
)