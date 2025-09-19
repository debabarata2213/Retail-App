/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.android.uitest.screen.service_agreements

import android.view.View
import androidx.test.uiautomator.By
import androidx.test.uiautomator.Until
import com.backbase.android.business.journey.workspaces.R
import com.backbase.android.uitest.screen.common.isDisplayed
import com.backbase.android.uitest.screen.common.resourceName
import com.backbase.android.uitest.screen.common.waitForCondition
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import java.util.concurrent.TimeUnit

/**
 * Service agreement related robot methods.
 *
 * Note: Check methods `GenericRobotInteractions.kt` to fetch common UI test functions.
 */

object ServiceAgreementSelectorScreen : Screen<ServiceAgreementSelectorScreen>() {

    private val workspacesScreenLogo = KImageView { withId(R.id.workspaceSelectorLogoImage) }
    private val workspacesContainer = KView { withId(R.id.container) }
    private val workspacesScreenTitle = KTextView { withId(R.id.workspaceSwitcherTitle) }
    private val lottieAnimation = KView { withId(R.id.endTransitionBackground) }

    fun isScreenDisplayed() {
        workspacesContainer.isDisplayed()
        workspacesScreenLogo.isDisplayed()
        workspacesScreenTitle.isDisplayed()
        workspacesListRecycler.isDisplayed()
    }

    fun hasLottieAnimation() {
        lottieAnimation.isDisplayed()
    }

    fun selectOrWaitForServiceAgreementSelection(serviceAgreementName: String? = null) {
        val progressBarGoneCondition = Until.gone(By.res(resourceName(R.id.progressBar)))
        waitForCondition(progressBarGoneCondition, TIMEOUT, TimeUnit.SECONDS)

        // code block select first service agreement if more than are available and displayed
        val isRecyclerViewVisible = workspacesListRecycler.view.interaction.isDisplayed()

        when {
            isRecyclerViewVisible -> {
                if (serviceAgreementName != null) {
                    workspacesListRecycler.childWith<Workspace> {
                        withDescendant {
                            withText(serviceAgreementName)
                        }
                    }.click()
                } else {
                    workspacesListRecycler.childAt<Workspace>(0) {
                        workspaceName.click()
                    }
                    waitForCondition(progressBarGoneCondition, TIMEOUT, TimeUnit.SECONDS)
                }
            }
        }
    }

    private val workspacesListRecycler: KRecyclerView = KRecyclerView({
        withId(R.id.workspaceListView)
    }, itemTypeBuilder = {
        itemType(::Workspace)
    })

    private class Workspace(parent: Matcher<View>) : KRecyclerItem<Workspace>(parent) {
        val workspaceName = KTextView(parent) {
            withId(R.id.workspaceName)
            withSibling {
                withId(R.id.continueWith)
            }
        }
    }

    private const val TIMEOUT = 10 // in seconds
}