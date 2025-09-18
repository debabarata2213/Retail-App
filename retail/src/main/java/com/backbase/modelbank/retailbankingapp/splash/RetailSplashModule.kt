/*
* Created by Backbase R&D B.V. on 07/07/2024.
*/
package com.backbase.modelbank.retailbankingapp.splash

import com.airbnb.lottie.LottieDrawable
import com.backbase.android.app.splash.SplashAnimationProvider
import com.backbase.android.app.splash.splashModule
import com.backbase.deferredresources.animation.lottie.DeferredLottieDrawable
import com.backbase.modelbank.retailbankingapp.R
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
                RetailSplashRouter(
                    appRouting = get(),
                    localeSelectorConfiguration = get(),
                    authenticationUseCase = get()
                )
            }
        }
    }
