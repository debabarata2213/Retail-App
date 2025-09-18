/*
 * Created by Backbase R&D B.V. on 17/10/24.
 */
package com.backbase.android.app.banner.carousel

import android.content.Context
import android.util.AttributeSet
import android.view.View
import androidx.annotation.VisibleForTesting
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.doOnLayout
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentContainerView
import androidx.fragment.app.commitNow
import com.backbase.engagementchannels.banners.carousel.BannersCarousel

/**
 * Custom view for displaying a banner carousel widget.
 *
 * This view is responsible for rendering a banner carousel widget in the UI.
 *
 * @property mContext The context used for creating the view.
 * @property attrs The set of attributes for initializing the view, or null if no attributes are provided.
 * @property defStyleAttr The default style attribute for the view, or 0 if no default style attribute is provided.
 */
class CarouselBannerViewProvider(
    mContext: Context,
    attrs: AttributeSet?,
    defStyleAttr: Int,
) : ConstraintLayout(mContext, attrs, defStyleAttr) {

    private var screen: BannerScreen = BannerScreen.DEFAULT

    private var bannerConfigurationProvider: CarouselBannerConfigurationProvider =
        DefaultCarouselBannerConfigurationProvider()

    @VisibleForTesting(otherwise = VisibleForTesting.PRIVATE)
    var mContext: Context? = context

    constructor(
        context: Context,
        screen: BannerScreen = BannerScreen.DEFAULT,
        bannerConfiguration: CarouselBannerConfigurationProvider = DefaultCarouselBannerConfigurationProvider()
    ) : this(
        context,
        null
    ) {
        this.screen = screen
        this.bannerConfigurationProvider = bannerConfiguration
        initView()
    }

    private constructor(context: Context, attrs: AttributeSet?) : this(context, attrs, 0) {
    }

    @VisibleForTesting(otherwise = VisibleForTesting.PRIVATE)
    internal fun initView() {
        (mContext as? FragmentActivity)?.let { activity ->
            val activityFragmentManager = activity.supportFragmentManager

            if (activityFragmentManager.fragments.isNotEmpty()) {
                val fragmentFactory =
                    CarouselBannerFragmentFactory(screen, bannerConfigurationProvider)
                activityFragmentManager.fragmentFactory = fragmentFactory

                // Create a new container for carousel fragment
                val fragmentContainerView = FragmentContainerView(activity).apply {
                    id = View.generateViewId() // Generate a unique ID
                    layoutParams = LayoutParams(
                        LayoutParams.MATCH_PARENT,
                        LayoutParams.WRAP_CONTENT
                    ).apply {
                        startToStart = LayoutParams.PARENT_ID
                        endToEnd = LayoutParams.PARENT_ID
                    }
                }

                // add the carousel container in the root view
                addView(fragmentContainerView)

                // add the fragment to the fragment container view
                doOnLayout {
                    val childFragmentManager =
                        activityFragmentManager.fragments[0].childFragmentManager
                    childFragmentManager.commitNow {
                        replace(
                            fragmentContainerView.id,
                            fragmentFactory.instantiate(
                                activity.classLoader,
                                BannersCarousel::class.java.name
                            )
                        )
                    }
                }
            }
        }
    }
}

/**
 * Enum class representing different banner screens.
 */
enum class BannerScreen {
    /**
     * Default banner screen.
     */
    DEFAULT,

    /**
     * Login public banner screen.
     */
    LOGIN,

    /**
     * Pockets screen banners.
     */
    POCKETS
}