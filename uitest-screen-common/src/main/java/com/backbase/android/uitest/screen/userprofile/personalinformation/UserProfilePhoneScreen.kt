package com.backbase.android.uitest.screen.userprofile.personalinformation

import com.backbase.android.identity.journey.userprofile.R
import io.github.kakaocup.kakao.dialog.KAlertDialog
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object UserProfilePhoneScreen : Screen<UserProfilePhoneScreen>() {

    private val deleteBtn = KButton { withId(R.id.action_remove) }
    private val addressInput = KEditText { withId(R.id.userProfileJourney_addPhoneNumberScreen_textInput) }
    private val typeRecyclerView = KRecyclerView(
        { withId(R.id.userProfileJourney_addPhoneNumberScreen_phoneTypeRecyclerView) },
        itemTypeBuilder = {
            itemType(::UserProfileInformationTypeField)
            itemType(::UserProfileInformationPrimaryField)
        }
    )
    private val submitBtn = KButton { withId(R.id.userProfileJourney_addPhoneNumberScreen_okButton) }

    fun submit(number: String, type: String, isPrimary: Boolean) {
        addressInput.clearText()
        addressInput.typeText(number)
        typeRecyclerView.childWith<UserProfileInformationTypeField> {
            withDescendant {
                withText(type)
            }
        } perform {
            click()
        }
        typeRecyclerView.lastChild<UserProfileInformationPrimaryField> {
            setToggle(isPrimary)
        }
        submitBtn.click()
    }

    fun delete() {
        deleteBtn.click()
        KAlertDialog()
            .positiveButton.click()
    }
}