/*
* Created by Backbase R&D B.V. on 29/07/2024.
*/
package com.backbase.android.app.splash

import com.backbase.deferredresources.animation.lottie.DeferredLottieDrawable

/**
 * Provides a Lottie Animation to be run on [SplashScreen].
 */
fun interface SplashAnimationProvider {

    /**
     * Returns a [DeferredLottieDrawable] to be resolved and played.
     *
     * @return DeferredLottieDrawable
     */
    fun provideLottieAnimation(): DeferredLottieDrawable
}