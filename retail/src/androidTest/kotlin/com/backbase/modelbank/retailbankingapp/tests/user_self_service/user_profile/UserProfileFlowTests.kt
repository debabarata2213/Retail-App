package com.backbase.modelbank.retailbankingapp.tests.user_self_service.user_profile

import com.backbase.android.identity.journey.userprofile.UserProfileJourneyScope
import com.backbase.android.identity.journey.userprofile.family.UserProfileEntitlementData
import com.backbase.android.retail.feature_filter.UserEntitlementFeatureFilterUseCase
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
import com.backbase.android.uitest.screen.userprofile.personalinformation.UserProfileAddressModel
import com.backbase.android.uitest.screen.userprofile.personalinformation.UserProfileAddressScreen
import com.backbase.android.uitest.screen.userprofile.personalinformation.UserProfileEmailScreen
import com.backbase.android.uitest.screen.userprofile.personalinformation.UserProfileScreen
import com.backbase.android.uitest.screen.userprofile.userProfileEmailScreen
import com.backbase.android.uitest.screen.userprofile.userProfilePhoneNumberScreen
import com.backbase.android.uitest.screen.userprofile.userProfileScreen
import com.backbase.modelbank.retailbankingapp.tests.authentication.common.IdentityBaseTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.koin.core.context.loadKoinModules
import org.koin.core.context.unloadKoinModules
import org.koin.core.module.Module
import org.koin.dsl.module

class UserProfileFlowTests : IdentityBaseTest() {

    companion object {
        const val emailAddress = "testEmail@test.com"
        const val editedEmailAddress = "testEditedEmail@test.com"
        const val emailAddressType = "Work"
        const val secondEmailAddressType = "Personal"

        const val phoneNumber = "+987654321"
        const val editedPhoneNumber = "+6789054321"
        const val phoneNumberType = "Work"
        const val secondPhoneNumberType = "Home"

        val editedAddress = UserProfileAddressModel(
            "Line 1",
            "Line 2",
            "Line 3",
            "City",
            "AK",
            "123456"
        )
    }

    private val testModule: Module = module {
        scope<UserProfileJourneyScope> {
            scoped {
                UserEntitlementFeatureFilterUseCase(get())
            }
        }
    }

    @Before
    fun setUp() {
        loadKoinModules(testModule)
        UserProfileUiTestUtils.setup(
            appInitializationRule = appInitializationRule
        )
    }

    @After
    fun tearDown() {
        unloadKoinModules(testModule)
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun test_managingPhoneAndEmailAddresses() = run {
        UserProfileUiTestUtils.launchUserProfile()

        step("handle email addresses") {
            testEmailAddress()
        }

        step("handle phone numbers") {
            testPhoneNumbers()
        }

        step("handle postal addresses") {
            testPostalAddress()
        }
    }

    @Test
    fun givenUserProfileReadOnly_itShowsUpAsNonEditable() = run {
        unloadKoinModules(testModule)

        loadKoinModules(module {
            scope<UserProfileJourneyScope> {
                scoped {
                    UserProfileEntitlementData(isUserProfileReadOnly = true)
                }
            }
        })

        UserProfileUiTestUtils.launchUserProfile()

        userProfileScreen {
            editingIsDisabled()
        }
    }

    private fun testEmailAddress() {
        userProfileScreen {
            deleteEmailsIfMoreThanOne()
            tapOnAddEmailAddress()
        }

        UserProfileEmailScreen {
            submit(emailAddress, emailAddressType, false)
        }
        val isWorkEmailVisible = userProfileScreen {
            isEmailVisible(emailAddress, emailAddressType, false)
        }

        if (!isWorkEmailVisible)
            userProfileEmailScreen {
                submit(emailAddress, secondEmailAddressType)

            }

        val isPersonalEmailVisible = userProfileScreen {
            isEmailVisible(emailAddress, secondEmailAddressType)
        }

        when {
            isWorkEmailVisible -> {
                userProfileScreen {
                    editEmailAddress(emailAddress)
                }

                userProfileEmailScreen {
                    submit(editedEmailAddress, emailAddressType, false)
                }
                userProfileScreen {
                    isEmailVisible(editedEmailAddress, emailAddressType, false)
                }

                // Remove the valid email
                userProfileScreen {
                    editEmailAddress(editedEmailAddress)
                }

                userProfileEmailScreen {
                    deleteEmail()
                }

                userProfileScreen {
                    isEmailNotVisible(editedEmailAddress, emailAddressType)
                }
            }

            isPersonalEmailVisible -> {
                userProfileScreen {
                    editEmailAddress(emailAddress)
                }

                userProfileEmailScreen {
                    submit(editedEmailAddress, secondEmailAddressType, false)
                }
                userProfileScreen {
                    isEmailVisible(editedEmailAddress, secondEmailAddressType, false)
                }

                // Remove the valid email
                userProfileScreen {
                    editEmailAddress(editedEmailAddress)
                }

                userProfileEmailScreen {
                    deleteEmail()
                }

                userProfileScreen {
                    isEmailNotVisible(editedEmailAddress, secondEmailAddressType)
                }
            }
        }
    }

    private fun testPhoneNumbers() {
        userProfileScreen {
            deletePhonesIfMoreThanOne()
            tapOnAddPhoneNumber()
        }

        userProfilePhoneNumberScreen {
            submit(phoneNumber, phoneNumberType, false)
        }

        val isWorkPhoneNumberVisible = userProfileScreen {
            isPhoneNumberVisible(phoneNumber, phoneNumberType, false)
        }

        if (!isWorkPhoneNumberVisible) {
            userProfilePhoneNumberScreen {
                submit(phoneNumber, secondPhoneNumberType)
            }
        }

        val isPersonalPhoneNumberVisible = userProfileScreen {
            isPhoneNumberVisible(phoneNumber, secondPhoneNumberType)
        }

        when {
            // if work phone number was added we edit it and delete at the end
            isWorkPhoneNumberVisible -> {
                userProfileScreen {
                    editPhoneNumber(phoneNumber)
                }

                userProfilePhoneNumberScreen {
                    submit(editedPhoneNumber, emailAddressType)
                }

                userProfileScreen {
                    isPhoneNumberVisible(editedPhoneNumber, emailAddressType)
                }

                // Remove the valid phone number
                userProfileScreen {
                    editPhoneNumber(editedPhoneNumber)
                }

                userProfilePhoneNumberScreen {
                    deletePhoneNumber()
                }

                userProfileScreen {
                    isPhoneNumberNotVisible(editedPhoneNumber, emailAddressType)
                }
            }


            // if personal phone number was added we edit it and delete at the end
            isPersonalPhoneNumberVisible -> {
                userProfileScreen {
                    editPhoneNumber(phoneNumber)
                }

                userProfilePhoneNumberScreen {
                    submit(editedPhoneNumber, emailAddressType)
                }

                userProfileScreen {
                    isPhoneNumberVisible(editedPhoneNumber, emailAddressType)
                }

                // Remove the valid phone number
                userProfileScreen {
                    editPhoneNumber(editedPhoneNumber)
                }

                userProfilePhoneNumberScreen {
                    deletePhoneNumber()
                }

                userProfileScreen {
                    isPhoneNumberNotVisible(editedPhoneNumber, emailAddressType)
                }
            }
        }
    }

    private fun testPostalAddress() {
        // With only a single address, it's not possible to add and delete
        UserProfileScreen {
            editLastPostalAddress()
        }

        UserProfileAddressScreen {
            submit(
                editedAddress,
                "Home",
                true
            )
        }

        IdentityPasscodeScreen {
            enterPasscodeForTransaction(userCredentials.passcode)
        }

        UserProfileScreen {
            isAddressVisible(editedAddress, "Home", true)
        }

        UserProfileUiTestUtils.setOriginalAddress(userCredentials.passcode)
    }
}
