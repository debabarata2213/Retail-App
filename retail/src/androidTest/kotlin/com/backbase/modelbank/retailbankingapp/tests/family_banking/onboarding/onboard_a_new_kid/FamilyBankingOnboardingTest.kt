package com.backbase.modelbank.retailbankingapp.tests.family_banking.onboarding.onboard_a_new_kid

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.aboutyou.aboutYouPage
import com.backbase.modelbank.retailbankingapp.screen.questionnaire.questionnairePage
import com.backbase.modelbank.retailbankingapp.screen.terms_and_conditions.fBTnCPage
import com.backbase.modelbank.retailbankingapp.screen.walkthrough.walkthroughPage
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import io.github.kakaocup.kakao.common.views.KView
import org.junit.After
import org.junit.Before
import org.junit.Test

/**
 * Tests the family banking onboarding process for the Backbase retail app.
 * This class verifies that a new user can successfully navigate through the app's
 * onboarding flow, entering details as a parent or legal guardian and setting up
 * an account for a child. It ensures that all necessary UI components are accessible
 * and functional, simulating user interaction from the initial login up to the final
 * submission of the child's identification number.
 */
class FamilyBankingOnboardingTest : BaseTest() {

    @Before
    override fun launchApp() {
        userName = userData.usernameFamily
        super.launchApp()
        // Prepares the application for testing by navigating to the correct starting point
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
            }
            TopBar {
                openFamily()
            }
            // Initiates the process to create a new account
            KView { withText("New account") }.click()
        }
    }

    /**
     * Resets the application to a clean state after testing
     */
    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun givenAppIsLaunched_whenNewUserClicksOnNewToBackbaseButton_thenUserIsAbleToLaunchFamilyBankingOnboarding() = run {
        delay()

        // Completes the walkthrough process ensuring the next button functions correctly across different screens
        completeWalkthrough()

        delay()

        // Facilitates user's choice between registering as a parent or a legal guardian, and verifies legal conditions acceptance
        completeLegalGuardianSelection()

        delay()

        // Gathers and verifies user input regarding child details, crucial for personalized account setup
        enterAboutYouDetails()

        delay()

        // Submits the identification number which is mandatory for account creation, validating the input field's functionality
        submitIdentificationNumber()
    }

    /**
     * Navigates through introductory pages of the app ensuring each "Next" button leads correctly to the subsequent page
     */
    private fun completeWalkthrough() {
        walkthroughPage {
            checkNextButtonIsDisplayed()
            clickNextButton()
            checkNextButtonIsDisplayed()
            clickNextButton()
            checkNextButtonIsDisplayed()
            clickNextButton()
        }
    }

    /**
     * Verifies the UI elements related to legal guardianship and parental status, and processes the user's selection
     */
    private fun completeLegalGuardianSelection() {
        fBTnCPage {
            checkLegalGuardianRadioButtonIsDisplayed()
            checkParentRadioButtonIsDisplayed()
            checkContinueButtonIsDisplayed()
            checkTermsAndConditionsCheckboxIsDisplayed()
            checkTermsAndConditionsTextIsDisplayed()
            checkTermsAndConditionsIsDisplayed()
            checkDescriptionIsDisplayed()
            selectLegalGuardian()  // User is allowed to select legal guardian status
            selectParent()  // Alternatively, user can confirm they are the parent
            clickTermsAndConditions()  // Ensures user acknowledges the terms and conditions
            clickContinueButton()  // Moves the process forward after validations
        }
    }

    /**
     * Fills in personal details about the child for whom the account is being set up, and checks if all fields are interactable
     */
    private fun enterAboutYouDetails() {
        aboutYouPage {
            fillAllAboutYouData(
                name = "Harry",
                lastName = "Potter",
                monthOfBirth = "7",
                dayOfBirth = "23",
                yearOfBirth = "2010",
            )
            checkLastNameFieldIsDisplayed()
            checkFirstNameFieldIsDisplayed()
            checkContinueButtonIsDisplayed()
            clickContinueButton()  // Submits the child's details to the server
        }
    }

    /**
     * Completes the identification process by entering a valid ID number and submitting it for verification
     */
    private fun submitIdentificationNumber() {
        questionnairePage {
            checkIdentificationNumberFieldIsDisplayed()
            fillIdentificationNumber("123456789")  // Assumes a dummy ID for testing purposes
            clickSubmitButton()  // Final submission for the ID number, crucial for account creation
        }
    }

    private fun delay() = Thread.sleep(500)

}
