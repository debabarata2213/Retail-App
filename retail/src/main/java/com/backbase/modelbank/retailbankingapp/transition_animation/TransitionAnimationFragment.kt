package com.backbase.modelbank.retailbankingapp.transition_animation

import android.animation.Animator
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.airbnb.lottie.LottieAnimationView
import com.airbnb.lottie.LottieDrawable
import com.backbase.android.business.journey.common.extensions.navigateSafe
import com.backbase.deferredresources.animation.lottie.DeferredLottieDrawable
import com.backbase.modelbank.retailbankingapp.R


class TransitionAnimationFragment : Fragment(R.layout.fragment_transition_animation) {

    private val endTransitionBackground: LottieAnimationView
        get() = requireNotNull(view?.findViewById(R.id.endTransitionBackground))

    private var isAnimationEnd = false

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val animDrawable = DeferredLottieDrawable.Resource(
            rawResId = R.raw.dashboard_transition
        ).resolve(requireContext())

        startTransitionAnimation(animDrawable, ::navigateToHome)
    }

    override fun onResume() {
        super.onResume()
        if (isAnimationEnd) {
            navigateToHome()
        }
    }

    private fun navigateToHome() {
        findNavController().navigateSafe(
            R.id.transition_animation_screen_home_tab
        )
    }

    private fun startTransitionAnimation(
        animationDrawable: Drawable?,
        doAfterTransition: () -> Unit
    ) {
        if (animationDrawable is LottieDrawable) {
            animationDrawable.addAnimatorListener(object : Animator.AnimatorListener {
                override fun onAnimationEnd(animation: Animator) {
                    isAnimationEnd = true
                    if (isAdded) {
                        doAfterTransition()
                    }
                }

                override fun onAnimationStart(animation: Animator) = Unit
                override fun onAnimationCancel(animation: Animator) = Unit
                override fun onAnimationRepeat(animation: Animator) = Unit
            })

            endTransitionBackground.setImageDrawable(animationDrawable)
            endTransitionBackground.isVisible = true
            animationDrawable.playAnimation()
        } else {
            doAfterTransition()
        }
    }
}
