package com.backbase.modelbank.retailbankingapp.journey.di_dashboard

import android.content.Context
import com.backbase.android.app.AppBottomMenuNavSelection
import com.backbase.android.app.SelectBottomItem
import com.backbase.deferredresources.text.resolveToString
import com.backbase.modelbank.retailbankingapp.R
import com.google.common.truth.Truth.assertThat
import io.mockk.CapturingSlot
import io.mockk.Runs
import io.mockk.confirmVerified
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

class RetailDiAumTileRouterTest {

    @Test
    fun `verify the Investing tab opens when view all clicked`() {
        val testTitle = "Test Title"
        val resIdSlot = CapturingSlot<Int>()
        val titleSlot = CapturingSlot<SelectBottomItem>()
        val context = mockk<Context> {
            every { getString(capture(resIdSlot)) } returns testTitle
        }
        val appBottomMenuSelector: AppBottomMenuNavSelection = mockk {
            every { select(capture(titleSlot)) } just Runs
        }

        val expectedTitleResId = R.string.usApp_mainMenu_investing

        val router = RetailDiAumTileRouter(
            appBottomMenuSelector = appBottomMenuSelector,
        )

        router.onButtonClick()

        assertThat(titleSlot.captured.title.resolveToString(context)).isEqualTo(testTitle)
        assertThat(resIdSlot.captured).isEqualTo(expectedTitleResId)
        verify {
            appBottomMenuSelector.select(any())
            context.getString(expectedTitleResId)
        }
        confirmVerified(appBottomMenuSelector, context)
    }
}