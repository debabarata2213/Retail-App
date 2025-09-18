package com.backbase.android.uitest.screen.userprofile.personalinformation

import com.backbase.android.retail.journey.test.hideKeyboard
import com.backbase.android.identity.journey.userprofile.R
import io.github.kakaocup.kakao.dialog.KAlertDialog
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object UserProfileEmailScreen : Screen<UserProfileEmailScreen>() {

    private val deleteBtn = KButton { withId(R.id.action_remove) }
    private val submitBtn = KButton { withId(R.id.userProfileJourney_addEmailScreen_okButton) }
    private val addressInput = KEditText { withId(R.id.userProfileJourney_addEmailScreen_textInput) }
    private val typeRecyclerView = KRecyclerView(
        { withId(R.id.userProfileJourney_addEmailScreen_emailTypeRecyclerView) },
        itemTypeBuilder = {
            itemType(::UserProfileInformationTypeField)
            itemType(::UserProfileInformationPrimaryField)
        }
    )

    fun submit(email: String, type: String, isPrimary: Boolean) {
        addressInput.clearText()
        addressInput.typeText(email)
        typeRecyclerView.childWith<UserProfileInformationTypeField> {
            withDescendant {
                withText(type)
            }
        } perform {
            click()
        }
        hideKeyboard()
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