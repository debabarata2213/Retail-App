/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.modelbank.businessbankingapp.tests.common

import com.backbase.android.uitest.screen.common.ApplicationRobot
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.KRISTELCFO
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.PASSCODE
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.PASSWORD

internal fun ApplicationRobot.auth(
    username: String = KRISTELCFO,
    password: String = PASSWORD,
    passcode: String = PASSCODE
) {

    authenticate(
        username = username,
        password = password,
        passcode = passcode
    )
}