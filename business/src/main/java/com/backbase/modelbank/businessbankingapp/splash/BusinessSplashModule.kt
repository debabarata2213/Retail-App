/*
* Created by Backbase R&D B.V. on 07/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.splash

import com.backbase.android.app.splash.SplashAnimationProvider
import com.backbase.android.app.splash.splashModule
import com.backbase.deferredresources.animation.lottie.DeferredLottieDrawable
import com.backbase.modelbank.businessbankingapp.R
import org.koin.core.module.Module
import org.koin.dsl.module

internal fun splashModule(): Module =
    module {
        splashModule {
            splashAnimationProvider = {
                SplashAnimationProvider {
                    DeferredLottieDrawable.Resource(
                        rawResId = R.raw.splash_lottie
                    ) {
                        playAnimation()
                    }
                }
            }
            splashRouter = {
                BusinessSplashRouter(get())
            }
        }
    }
