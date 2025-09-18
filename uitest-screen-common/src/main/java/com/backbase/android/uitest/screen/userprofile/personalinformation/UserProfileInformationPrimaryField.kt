package com.backbase.android.uitest.screen.userprofile.personalinformation

import android.view.View
import android.widget.Checkable
import androidx.test.espresso.UiController
import androidx.test.espresso.ViewAction
import androidx.test.espresso.action.CoordinatesProvider
import com.backbase.android.identity.journey.userprofile.R
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.switch.KSwitch
import org.hamcrest.BaseMatcher
import org.hamcrest.Description
import org.hamcrest.Matcher
import org.hamcrest.core.Is

class UserProfileInformationPrimaryField(parent: Matcher<View>) : KRecyclerItem<UserProfileInformationPrimaryField>(parent) {

    private val toggle = KSwitch(parent) { withId(R.id.userProfileJourney_primaryToggle) }

    override fun click(location: CoordinatesProvider) {
        toggle.click(location)
    }

    fun setToggle(enabled: Boolean) = object : ViewAction {
        val checkableViewMatcher = object : BaseMatcher<View>() {
            override fun matches(item: Any?): Boolean = Is.isA<Checkable>(Checkable::class.java).matches(item)
            override fun describeTo(description: Description?) {
                description?.appendText("is Checkable instance ")
            }
        }

        override fun getConstraints(): BaseMatcher<View> = checkableViewMatcher
        override fun getDescription(): String? = null
        override fun perform(uiController: UiController?, view: View) {
            val checkableView: Checkable = view as Checkable
            checkableView.isChecked = enabled
        }
    }
}