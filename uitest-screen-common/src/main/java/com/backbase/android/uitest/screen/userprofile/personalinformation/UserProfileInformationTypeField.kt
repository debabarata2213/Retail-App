package com.backbase.android.uitest.screen.userprofile.personalinformation

import android.view.View
import androidx.test.espresso.action.CoordinatesProvider
import com.backbase.android.identity.journey.userprofile.R
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.text.KButton
import org.hamcrest.Matcher

class UserProfileInformationTypeField(parent: Matcher<View>) : KRecyclerItem<UserProfileInformationTypeField>(parent) {

    private val toggleBtn = KButton(parent) { withId(R.id.userProfileJourney_typeRadioButton) }

    override fun click(location: CoordinatesProvider) {
        toggleBtn.click(location)
    }
}
