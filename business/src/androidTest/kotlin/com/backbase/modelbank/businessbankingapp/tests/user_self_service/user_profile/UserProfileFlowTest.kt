package com.backbase.modelbank.businessbankingapp.tests.user_self_service.user_profile

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.TestData.Companion.EMAIL_ADDRESS_TYPE
import com.backbase.android.uitest.screen.TestData.Companion.PHONE_NUMBER_TYPE
import com.backbase.android.uitest.screen.TestData.Companion.SECOND_EMAIL_ADDRESS_TYPE
import com.backbase.android.uitest.screen.TestData.Companion.SECOND_PHONE_NUMBER_TYPE
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.BORY_COFFEE_SA
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.NEW_PASSCODE
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.PASSCODE
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.VALID_EMAIL_ADDRESS
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.VALID_PHONE_NUMBER
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.identity.identityCompleteScreen
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.android.uitest.screen.identity.identityWelcomeBackPasscodeScreen
import com.backbase.android.uitest.screen.identity.identityWelcomeBackScreen
import com.backbase.android.uitest.screen.moremenu.moreMenuScreen
import com.backbase.android.uitest.screen.userprofile.userProfileEmailScreen
import com.backbase.android.uitest.screen.userprofile.userProfilePhoneNumberScreen
import com.backbase.android.uitest.screen.userprofile.userProfileScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import io.qameta.allure.kotlin.Allure.step
import org.junit.Before
import org.junit.Test

class UserProfileFlowTest : BaseTest() {

    @Before
    fun setup() {
        step("Login using valid credential") {
            authorize()
        }
    }

    private fun openUserProfileScreen() {
        HeaderTab {
            tapOnAvatar()
        }

        moreMenuScreen {
            waitForDisplay(R.id.more_journey_container)
            tapPersonalInformationButton(R.string.bb_more_menu_item_title_personal_info)
        }
    }

    @Test
    fun givenMoreMenuLaunched_whenChangePasscodeTapped_displaysChangePasscodeFlow(): Unit = run {
        step("Change Passcode Flow") {
            HeaderTab {
                tapOnAvatar()
            }

            moreMenuScreen {
                swipeToBottom()
                tapChangePasscodeButton(R.string.bb_more_menu_item_title_passcode)
            }

            identityPasscodeScreen {
                enterPasscodesForChange(PASSCODE, NEW_PASSCODE)
            }

            identityCompleteScreen {
                tapContinueButton()
            }

            moreMenuScreen {
                swipeToBottom()
                tapLogoutButton(R.string.bb_more_menu_item_title_logout)
                confirmLogout(R.string.bb_more_menu_dialog_button_logout)
            }

            identityWelcomeBackScreen {
                loginWithPasscode()
            }

            identityWelcomeBackPasscodeScreen {
                enterPasscode(NEW_PASSCODE)
            }

            application(appInitializationRule) {
                chooseServiceAgreement(BORY_COFFEE_SA)
            }

            bottomHub {
                bottomHubIsDisplayed()
            }
        }
    }

    @Test
    fun givenUserProfileScreenLaunched_whenManagingPhoneAndEmailAddresses_thenDataUpdates() = run {
        val testData = TestData()
        step("User profile screen is displayed") {
            openUserProfileScreen()

            userProfileScreen {
                screenIsDisplayed()
            }
        }
        step("Add/Edit/Delete Email address") {
            flakySafely { test_managingEmailAddresses(testData) }
        }
        step("Add/Edit/Delete Phone number") {
            flakySafely { test_managingPhoneNumbers(testData) }
        }
    }

    private fun test_managingEmailAddresses(testData: TestData) {
        val emailAddress = testData.getRandomEmailAddress()
        val secondEmailAddress = testData.getRandomEmailAddress()

        // delete emails if more than 1 and then add one more
        userProfileScreen {
            deleteEmailsIfMoreThanOne()
            tapOnAddEmailAddress()
        }

        userProfileEmailScreen {
            submit(emailAddress, EMAIL_ADDRESS_TYPE, isPrimary = true)
        }

        val isWorkEmailVisible = userProfileScreen {
            isEmailVisible(emailAddress, EMAIL_ADDRESS_TYPE.uppercase(), isPrimary = true)
        }

        // if work email was not added we are trying to add personal email
        if (!isWorkEmailVisible) userProfileEmailScreen {
            submit(secondEmailAddress, SECOND_EMAIL_ADDRESS_TYPE)
        }

        val isPersonalEmailVisible = userProfileScreen {
            isEmailVisible(secondEmailAddress, SECOND_EMAIL_ADDRESS_TYPE.uppercase())
        }

        when {
            // if work email was added we edit it and delete at the end
            isWorkEmailVisible -> {
                userProfileScreen {
                    editEmailAddress(emailAddress)
                }

                userProfileEmailScreen {
                    submit(VALID_EMAIL_ADDRESS, EMAIL_ADDRESS_TYPE)
                }
                userProfileScreen {
                    isEmailVisible(VALID_EMAIL_ADDRESS, EMAIL_ADDRESS_TYPE.uppercase())
                }

                // Remove the valid email
                userProfileScreen {
                    editEmailAddress(VALID_EMAIL_ADDRESS)
                }

                userProfileEmailScreen {
                    deleteEmail()
                }

                userProfileScreen {
                    isEmailNotVisible(VALID_EMAIL_ADDRESS, EMAIL_ADDRESS_TYPE.uppercase())
                }
            }
            // if personal email was added we edit it and delete at the end
            isPersonalEmailVisible -> {
                userProfileScreen {
                    editEmailAddress(secondEmailAddress)
                }
                userProfileEmailScreen {
                    submit(VALID_EMAIL_ADDRESS, SECOND_EMAIL_ADDRESS_TYPE)
                }
                userProfileScreen {
                    isEmailVisible(VALID_EMAIL_ADDRESS, SECOND_EMAIL_ADDRESS_TYPE.uppercase())
                }

                // Remove the valid email

                userProfileScreen {
                    editEmailAddress(VALID_EMAIL_ADDRESS)
                }

                userProfileEmailScreen {
                    deleteEmail()
                }

                userProfileScreen {
                    isEmailNotVisible(VALID_EMAIL_ADDRESS, SECOND_EMAIL_ADDRESS_TYPE.uppercase())
                }
            }
        }
    }

    private fun test_managingPhoneNumbers(testData: TestData) {
        val phoneNumber = testData.getRandomPhoneNumber()
        val secondPhoneNumber = testData.getRandomPhoneNumber()

        // Add alternative primary phone number

        userProfileScreen {
            deletePhonesIfMoreThanOne()
            tapOnAddPhoneNumber()
        }

        userProfilePhoneNumberScreen {
            submit(phoneNumber, PHONE_NUMBER_TYPE, isPrimary = true)
        }

        val isWorkPhoneNumberVisible = userProfileScreen {
            isPhoneNumberVisible(phoneNumber, PHONE_NUMBER_TYPE.uppercase(), isPrimary = true)
        }

        // if work phone number was not added we are trying to add personal phone number
        if (!isWorkPhoneNumberVisible) {
            userProfilePhoneNumberScreen {
                submit(secondPhoneNumber, SECOND_PHONE_NUMBER_TYPE)
            }
        }

        val isPersonalPhoneNumberVisible = userProfileScreen {
            isPhoneNumberVisible(secondPhoneNumber, SECOND_PHONE_NUMBER_TYPE.uppercase())
        }

        when {
            // if work phone number was added we edit it and delete at the end
            isWorkPhoneNumberVisible -> {
                userProfileScreen {
                    editPhoneNumber(phoneNumber)
                }

                userProfilePhoneNumberScreen {
                    submit(secondPhoneNumber, PHONE_NUMBER_TYPE)
                }
                userProfileScreen {
                    isPhoneNumberVisible(secondPhoneNumber, PHONE_NUMBER_TYPE.uppercase())
                }

                // Remove the valid phone number
                userProfileScreen {
                    editPhoneNumber(secondPhoneNumber)
                }

                userProfilePhoneNumberScreen {
                    deletePhoneNumber()
                }

                userProfileScreen {
                    isPhoneNumberNotVisible(secondPhoneNumber, PHONE_NUMBER_TYPE.uppercase())
                }
            }

            // if personal phone number was added we edit it and delete at the end
            isPersonalPhoneNumberVisible -> {
                userProfileScreen {
                    editPhoneNumber(secondPhoneNumber)
                }
                userProfilePhoneNumberScreen {
                    submit(VALID_PHONE_NUMBER, SECOND_PHONE_NUMBER_TYPE)
                }
                userProfileScreen {
                    isPhoneNumberVisible(VALID_PHONE_NUMBER, SECOND_PHONE_NUMBER_TYPE.uppercase())
                }

                // Remove the valid phone number

                userProfileScreen {
                    editPhoneNumber(VALID_PHONE_NUMBER)
                }

                userProfilePhoneNumberScreen {
                    deletePhoneNumber()
                }

                userProfileScreen {
                    isPhoneNumberNotVisible(
                        VALID_PHONE_NUMBER, SECOND_PHONE_NUMBER_TYPE.uppercase()
                    )
                }
            }
        }
    }
}
