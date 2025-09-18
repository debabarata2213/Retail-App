package com.backbase.android.uitest.screen.userprofile.personalinformation

import com.backbase.android.identity.journey.userprofile.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen

object UserProfileScreen : Screen<UserProfileScreen>() {

    private val screen = KView { withId(R.id.userProfileJourney_personalInformationScreen_container) }
    private val addressSection = UserProfileScreenCard {
        withId(R.id.userProfileJourney_personalInformationScreen_addressCard)
    }
    private val emailSection = UserProfileScreenCard {
        withId(R.id.userProfileJourney_personalInformationScreen_emailCard)
    }
    private val phoneSection = UserProfileScreenCard {
        withId(R.id.userProfileJourney_personalInformationScreen_phoneNumberCard)
    }

    fun checkIfUserProfileIsDisplayed() {
        screen.isDisplayed()
    }

    fun isEmailVisible(address: String, type: String, isPrimary: Boolean) {
        emailSection.lastCardContainsData(address, type, isPrimary)
    }

    fun isEmailCount(count: Int) {
        emailSection.containsChildCount(count)
    }

    fun addEmailAddress() {
        emailSection.addData()
    }

    fun editEmailAddress(address: String) {
        emailSection.editData(address)
    }

    fun editLastEmailAddress() {
        emailSection.editLast()
    }

    val numberOfEmails: Int
        get() = runCatching { emailSection.numberOfItems }.getOrDefault(0)

    fun isPhoneVisible(number: String, type: String, isPrimary: Boolean) {
        phoneSection.lastCardContainsData(number, type, isPrimary)
    }

    fun isPhoneCount(count: Int) {
        phoneSection.containsChildCount(count)
    }

    fun addPhoneNumber() {
        phoneSection.addData()
    }

    fun editPhoneNumber(number: String) {
        phoneSection.editData(number)
    }

    fun editLastPhoneNumber() {
        phoneSection.editLast()
    }

    fun isAddressVisible(addressModel: UserProfileAddressModel, type: String, isPrimary: Boolean) {
        addressSection.lastCardContainsData(addressModel.formattedAddress, type, isPrimary)
    }

    fun editLastPostalAddress() {
        addressSection.editLast()
    }

    val numberOfPhoneNumbers: Int
        get() = runCatching { phoneSection.numberOfItems }.getOrDefault(0)
}
