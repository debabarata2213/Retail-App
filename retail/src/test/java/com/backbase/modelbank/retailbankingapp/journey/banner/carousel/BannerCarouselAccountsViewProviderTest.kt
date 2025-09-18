package com.backbase.modelbank.retailbankingapp.journey.banner.carousel

import android.content.Context
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.CarouselBannerAccountsViewProvider
import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertNotNull
import org.junit.Before
import org.junit.Test

/**
 * Created by Backbase R&D B.V. on 17/10/2024.
 */
class BannerCarouselAccountsViewProviderTest{
    private lateinit var mUsBannerCarouselWidgetImpl: CarouselBannerAccountsViewProvider
    private var mockContext: Context = mockk(relaxed = true)
    @Before
    fun setup() {
        mUsBannerCarouselWidgetImpl = CarouselBannerAccountsViewProvider()
        every { mockContext.applicationContext } returns mockContext
    }
    @Test
    fun testGetView_NotNull() {
        val view = mUsBannerCarouselWidgetImpl.getView(mockContext)
        // Asserting that the returned view is not null
        assertNotNull(view)
    }
}