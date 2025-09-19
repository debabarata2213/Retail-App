/*
 * Created by Backbase R&D B.V. on 28/01/2025.
 */
package com.backbase.modelbank.retailbankingapp.journey.pockets

import android.content.Context
import android.view.View
import com.backbase.android.app.banner.carousel.BannerScreen
import com.backbase.android.app.banner.carousel.CarouselBannerViewProvider
import com.backbase.android.retail.journey.pockets.util.ViewProvider
import com.backbase.modelbank.retailbankingapp.journey.banner.carousel.RetailCarouselBannerConfigurationProvider

/**
 * Implementation of the [ViewProvider] interface for a banner carousel widget.
 * This class provides views for displaying banner carousels.
 */
class CarouselBannerPocketsViewProvider : ViewProvider {
    override fun getView(context: Context): View {
        return CarouselBannerViewProvider(
            context, screen = BannerScreen.POCKETS,
            bannerConfiguration = RetailCarouselBannerConfigurationProvider()
        )
    }
}
