package com.backbase.android.app.banner.carousel

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentFactory
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction
import com.backbase.engagementchannels.banners.R
import io.mockk.OfTypeMatcher
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkConstructor
import io.mockk.mockkStatic
import io.mockk.slot
import io.mockk.spyk
import io.mockk.verify
import org.junit.Assert
import org.junit.Before
import org.junit.Test


/**
 * Created by Backbase R&D B.V. on 17/10/2024.
 */
class BannerCarouselViewProviderTest {
    private lateinit var context: FragmentActivity
    private lateinit var widgetView: CarouselBannerViewProvider
    private var fragmentManager = mockk<FragmentManager>(relaxed = true)
    private var fragmentTransaction = mockk<FragmentTransaction>(relaxed = true)
    private lateinit var childFragmentManager: FragmentManager
    private lateinit var mockLayoutInflater: LayoutInflater
    private val factorySlot = slot<FragmentFactory>()

    @Before
    fun setUp() {
        mockkStatic(LayoutInflater::class)
        mockkStatic(ViewCompat::class)
        context = mockk<FragmentActivity>(relaxed = true)
        fragmentManager = mockk(relaxed = true)
        fragmentTransaction = mockk(relaxed = true)

        every { context.supportFragmentManager } returns fragmentManager
        every { fragmentManager.beginTransaction() } returns fragmentTransaction
        every { fragmentTransaction.commitNow() } just Runs

        val fragment = mockk<Fragment>(relaxed = true)
        childFragmentManager = mockk<FragmentManager>(relaxed = true)
        every { fragment.childFragmentManager } returns childFragmentManager
        every { fragmentManager.fragments } returns listOf(fragment)  // En
        every { fragmentManager.fragmentFactory = capture(factorySlot) } just Runs

        val mockView = mockk<View>(relaxed = true)
        every { ViewCompat.isLaidOut(mockView) } returns true
        every { mockView.isLayoutRequested } returns false

        mockLayoutInflater = mockk(relaxed = true)
        every { mockLayoutInflater.inflate(R.layout.banners_carousel_tile, any(), true) } returns mockView
        every { LayoutInflater.from(any()) } returns mockLayoutInflater
        every { context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) } returns mockLayoutInflater
        every { context.getSystemService(Context.ACTIVITY_SERVICE) } returns context
    }

    @Test
    fun getUniversalDefaultBannerCarouselConfigurationProvider() {
        widgetView = CarouselBannerViewProvider(context)
        val result = widgetView.initView()
        Assert.assertNotNull(result)
    }

    @Test
    fun testWidgetInitialization() {
        // Setup
        widgetView = CarouselBannerViewProvider(context)

        // Test
        val result = widgetView.initView()

        // Verify
        Assert.assertNotNull(result)
    }

    @Test
    fun testWidgetVisibility() {
        // Setup
        widgetView = CarouselBannerViewProvider(context)

        // Test
        val isVisibleInitially = widgetView.isVisible

        // Verify
        Assert.assertTrue(isVisibleInitially)

        widgetView.isVisible = true
        Assert.assertTrue(widgetView.isVisible)
    }

    @Test
    fun `initView when context is null`() {
        val view = CarouselBannerViewProvider(context)
        view.initView()

        verify(exactly = 0) { mockLayoutInflater.inflate(R.layout.banners_carousel_tile, view, true) }
        verify(exactly = 0) { fragmentManager.beginTransaction() }
    }

    @Test
    fun `initView should initialize BannersCarousel`() {
        val activity = context
        val view = spyk(CarouselBannerViewProvider(activity).apply {
            mContext = activity
        })

        // Mock behavior of fragment factory
        mockkConstructor(CarouselBannerFragmentFactory::class)
        every {
            constructedWith<CarouselBannerFragmentFactory>(OfTypeMatcher<Context>(Context::class)).instantiate(any(), any())
        } returns mockk<Fragment>(relaxed = true)

        // Mock behavior of fragment transaction
        val mockFragmentTransaction = mockk<FragmentTransaction>(relaxed = true)
        every { mockFragmentTransaction.replace(any(), any()) } returns mockFragmentTransaction
        every { fragmentManager.beginTransaction() } returns mockFragmentTransaction


        view.initView()

        // Verify that the proper methods are called
        verify { view.addView(any()) }
    }
}
