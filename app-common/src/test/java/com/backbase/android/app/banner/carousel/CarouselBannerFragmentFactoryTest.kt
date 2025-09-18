package com.backbase.android.app.banner.carousel

import android.app.Application
import android.content.Context
import androidx.fragment.app.Fragment
import com.backbase.engagementchannels.banners.carousel.BannersCarousel
import com.backbase.engagementchannels.banners.data_provider.BannersDataProvider
import com.backbase.engagementchannels.banners.routers.CarouselBannerDeepRouter
import io.mockk.clearAllMocks
import io.mockk.mockk
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import org.koin.test.AutoCloseKoinTest
import org.koin.test.KoinTestRule

class CarouselBannerFragmentFactoryTest : AutoCloseKoinTest() {

    private val application = mockk<Application>()

    private lateinit var mockContext: Context
    private lateinit var carouselBannerConfigurationProvider: CarouselBannerConfigurationProvider
    private lateinit var usCarouselBannerFragmentFactory: CarouselBannerFragmentFactory
    private lateinit var carouselBannerDeepRouter: CarouselBannerDeepRouter

    @get:Rule
    val koinTestRule = KoinTestRule.create {
        this.androidContext(application)
        val context = mockk<Context>()
        modules(module {
            single {
                context
            }
            single<BannersDataProvider>(definition = mockk())
            single<CarouselBannerDeepRouter> {
                carouselBannerDeepRouter
            }
        })
    }

    @Before
    fun setUp() {
        carouselBannerConfigurationProvider = DefaultCarouselBannerConfigurationProvider()
        carouselBannerDeepRouter = mockk()
        mockContext = mockk()
        usCarouselBannerFragmentFactory =
            CarouselBannerFragmentFactory(BannerScreen.LOGIN, carouselBannerConfigurationProvider)
    }




    @After
    fun tearDown() {
        clearAllMocks()
    }

    @Test
    fun `instantiate should return usBannerCarouselFragmentFactory when className is banner carousel`() {
        val classLoader = ClassLoader.getSystemClassLoader()
        val fragment = usCarouselBannerFragmentFactory.instantiate(
            classLoader,
            BannersCarousel::class.java.name
        )

        // Assert
        Assert.assertEquals(BannersCarousel::class.java, fragment.javaClass)
    }

    @Test
    fun `instantiate should return super instantiate when className is not banner carousel`() {
        val classLoader = ClassLoader.getSystemClassLoader()
        val defaultFragment: Fragment = mockk()
        val fragment = usCarouselBannerFragmentFactory.instantiate(
            classLoader,
            defaultFragment::class.java.name
        )

        // Assert
        Assert.assertEquals(defaultFragment::class.java, fragment.javaClass)
    }
}
