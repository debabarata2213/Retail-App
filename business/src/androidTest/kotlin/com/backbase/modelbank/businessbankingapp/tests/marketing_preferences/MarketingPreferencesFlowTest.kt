package com.backbase.modelbank.businessbankingapp.tests.marketing_preferences

import com.backbase.android.uitest.screen.moremenu.moreMenuScreen
import com.backbase.android.uitest.screen.notifications.MarketingPreferencesScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import io.qameta.allure.kotlin.Allure.step
import org.junit.Before
import org.junit.Test

class MarketingPreferencesFlowTest : BaseTest() {

    @Before
    fun setup() {
        step("Login using valid credential") {
            authorize()
        }
    }

    @Test
    fun givenMoreMenuLaunched_whenMarketingPreferencesTapped_displaysMarketingPreferencesScreen(): Unit = run {
        step("Marketing Preferences Flow") {
            HeaderTab {
                tapOnAvatar()
            }

            moreMenuScreen {
                tapMarketingPreferencesButton(R.string.bb_more_menu_item_title_marketing_preferences)
            }

            MarketingPreferencesScreen {
                screenIsDisplayed()
            }

        }
    }
}
