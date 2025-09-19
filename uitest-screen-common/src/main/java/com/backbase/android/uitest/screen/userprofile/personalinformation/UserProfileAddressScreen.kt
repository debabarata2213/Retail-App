package com.backbase.android.uitest.screen.userprofile.personalinformation

import android.widget.ListView
import androidx.test.espresso.DataInteraction
import com.backbase.android.identity.journey.userprofile.R
import com.backbase.android.retail.journey.test.hideKeyboard
import io.github.kakaocup.kakao.dialog.KAlertDialog
import io.github.kakaocup.kakao.edit.KTextInputLayout
import io.github.kakaocup.kakao.list.KAbsListView
import io.github.kakaocup.kakao.list.KAdapterItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object UserProfileAddressScreen : Screen<UserProfileAddressScreen>() {
    private val postalAddressSearchView =
        KTextInputLayout { withId(R.id.address_input_search_layout) }
    private val line1TextView = KTextInputLayout { withId(R.id.address1_inputView) }
    private val line2TextView = KTextInputLayout { withId(R.id.address2_inputView) }
    private val line3TextView = KTextInputLayout { withId(R.id.extra1_inputView) }
    private val cityTextView = KTextInputLayout { withId(R.id.city_inputView) }
    private val stateTextView = KTextInputLayout { withId(R.id.state_inputView) }
    private val zipTextView = KTextInputLayout { withId(R.id.zip_inputView) }
    private val typeRecycler =
        KRecyclerView({ withId(R.id.userProfileJourney_addAddressScreen_addressTypeRecyclerView) },
            itemTypeBuilder = {
                itemType(::UserProfileInformationTypeField)
                itemType(::UserProfileInformationPrimaryField)
            })
    private val stateSpinner = KAbsListView({
        isInstanceOf(ListView::class.java)
    }, itemTypeBuilder = { itemType(UserProfileAddressScreen::StateItem) })

    class StateItem(i: DataInteraction) : KAdapterItem<StateItem>(i)

    private val submitButton = KButton { withId(R.id.userProfileJourney_addAddressScreen_okButton) }
    private val deleteButton = KButton { withId(R.id.action_remove) }

    fun submit(address: UserProfileAddressModel, type: String, isPrimary: Boolean) {
        line1TextView.edit.clearText()
        line1TextView.edit.typeText(address.line1)
        line2TextView.edit.clearText()
        line2TextView.edit.typeText(address.line2)
        closeSoftKeyboard()
        line3TextView.scrollTo()
        line3TextView.edit.clearText()
        line3TextView.edit.typeText(address.line3)
        closeSoftKeyboard()
        cityTextView.scrollTo()
        cityTextView.edit.clearText()
        cityTextView.edit.typeText(address.city)
        closeSoftKeyboard()
        stateTextView.edit.click()
        stateSpinner {
            inRoot { isPlatformPopup() }

            // There doesn't seem to be a sane way to automate arbitrary dropdown selection
            if (address.state == "WY") {
                lastChild<StateItem> { click() }
            } else {
                firstChild<StateItem> { click() }
            }
        }
        zipTextView.scrollTo()
        zipTextView.edit.clearText()
        zipTextView.edit.typeText(address.zip)
        closeSoftKeyboard()

        submit(type, isPrimary)
    }

    fun submit(type: String, isPrimary: Boolean) {
        typeRecycler.childWith<UserProfileInformationTypeField> {
            withDescendant {
                withText(type)
            }
        } perform {
            click()
        }
        hideKeyboard()
        typeRecycler.lastChild<UserProfileInformationPrimaryField> {
            setToggle(isPrimary)
        }
        submitButton.click()
    }

    fun delete() {
        deleteButton.click()
        KAlertDialog().positiveButton.click()
    }

    fun tapOnPostalAddressSearchView() {
        postalAddressSearchView.click()
    }
}

data class UserProfileAddressModel(
    val line1: String,
    val line2: String,
    val line3: String,
    val city: String,
    val state: String,
    val zip: String,
) {
    val formattedAddress: String = line1
//TODO return these changes when GC is stable.
    /**    val formattedAddress: String = line1
    get() {
    val postcodeLine = listOf(
    city, state, zip
    ).filter { it.isNotEmpty() }.joinToString(" ")
    val addressLines = listOf(
    listOf(line1, line2).filter { it.isNotEmpty() }.joinToString(" "),
    line3,
    postcodeLine
    )
    return addressLines.filter { it.isNotEmpty() }.joinToString("\n")
    }
     **/
}