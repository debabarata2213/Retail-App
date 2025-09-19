package com.backbase.android.uitest.screen.userprofile.personalinformation

import android.view.View
import com.backbase.android.identity.journey.userprofile.R
import com.backbase.android.uitest.screen.common.KAndroidXSearchView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import org.hamcrest.Matcher

object UserProfileAddressSearchScreen : Screen<UserProfileAddressSearchScreen>() {
    private val searchView = KAndroidXSearchView { withId(R.id.address_results_search) }
    private val addressesRecyclerView = KRecyclerView(
        { withId(R.id.address_results) },
        itemTypeBuilder = {
            itemType(UserProfileAddressSearchScreen::UserProfileAddressSearchField)
        }
    )

    class UserProfileAddressSearchField(parent: Matcher<View>) : KRecyclerItem<UserProfileAddressSearchField>(parent)

    fun enterSearchAddress(address: String) {
        searchView.typeQuery(address)
    }

    fun tapOnSuggestedAddress(addressIndex: Int = 0) {
        addressesRecyclerView.childAt<UserProfileAddressSearchField>(addressIndex) {
            click()
        }
    }
}
