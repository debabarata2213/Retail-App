package com.backbase.modelbank.retailbankingapp.auth

import android.content.Context
import android.view.View
import com.backbase.android.identity.journey.authentication.welcomeback.carousel.ViewProvider
import com.backbase.android.app.banner.carousel.BannerScreen
import com.backbase.android.app.banner.carousel.CarouselBannerViewProvider
import com.backbase.modelbank.retailbankingapp.journey.banner.carousel.RetailCarouselBannerConfigurationProvider

/**
 * Created by Backbase R&D B.V. on 12/11/2024.
 *
 * Implementation of the [ViewProvider] interface for a banner carousel widget used in the Authentication Journey.
 * This class provides views for displaying banner carousels.
 */
class CarouselBannerAuthenticationViewProvider : ViewProvider {

    override fun getView(context: Context): View {
        return CarouselBannerViewProvider(context, screen= BannerScreen.LOGIN, bannerConfiguration = RetailCarouselBannerConfigurationProvider())
    }
}