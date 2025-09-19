/*
 * Created by Backbase R&D B.V. on 02/07/2024.
 */
package com.backbase.android.app.splash

import android.animation.Animator
import android.annotation.SuppressLint
import android.content.res.Configuration
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.airbnb.lottie.LottieDrawable
import com.backbase.android.app.R
import com.backbase.android.observability.Tracker
import com.backbase.android.observability.event.ScreenViewEvent
import com.backbase.deferredresources.DeferredColor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.viewModel
import com.backbase.android.design.R as DesignSystem

@SuppressLint("CustomSplashScreen")
class SplashScreen : Fragment(R.layout.fragment_splash) {

    private val viewModel by viewModel<SplashViewModel>()

    private val animationProvider: SplashAnimationProvider by inject()

    private val tracker: Tracker by inject()

    private val isAnimationFinished = MutableStateFlow(false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tracker.publish(lifecycleScope, ScreenViewEvent("splash", "splash"))

        if (savedInstanceState == null) {
            viewModel.initializeApp()
        }

        val backgroundView = view.findViewById<ImageView>(R.id.splash_image)
        backgroundView.setBackgroundColor(getSplashBackgroundColor().resolve(backgroundView.context))
        val backgroundDrawable =
            animationProvider.provideLottieAnimation().resolve(requireContext())
        backgroundDrawable?.run {
            listenLottie(this) {
                isAnimationFinished.value = true
            }

            backgroundView.setImageDrawable(this)
        }

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.RESUMED) {
                isAnimationFinished.collect {
                    if (it) {
                        viewModel.isAnimationRunning = false
                    }
                }
            }
        }
    }

    private fun getSplashBackgroundColor(): DeferredColor {
        return if (isInLightMode()) {
            DeferredColor.Attribute(DesignSystem.attr.colorBackgroundBrand)
        } else {
            DeferredColor.Attribute(DesignSystem.attr.colorBackgroundPage)
        }
    }

    private fun isInLightMode(): Boolean {
        val currentNightMode =
            resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
        return currentNightMode == Configuration.UI_MODE_NIGHT_NO
    }

    private fun listenLottie(lottieDrawable: LottieDrawable, postAnimation: () -> Unit) {
        lottieDrawable.addAnimatorListener(
            object : Animator.AnimatorListener {
                override fun onAnimationStart(animation: Animator) = Unit

                override fun onAnimationRepeat(animation: Animator) = Unit

                override fun onAnimationEnd(animation: Animator) {
                    postAnimation()
                }

                override fun onAnimationCancel(animation: Animator) {
                    postAnimation()
                }
            }
        )
    }
}
