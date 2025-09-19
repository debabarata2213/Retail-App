/*
 * Created by Backbase R&D B.V. on 09/10/2024.
 */
package com.backbase.modelbank.businessbankingapp.journey.overlay

import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.overlay.overlayModule
import com.backbase.android.clients.contentcardapiv1.api.OverlaysApi
import com.backbase.engagementchannels.banners.overlays.OverlaysConfiguration
import com.backbase.engagementchannels.banners.overlays.OverlaysManager
import com.backbase.engagementchannels.content_card_client_1_overlays_usecase.ContentCardClient1OverlaysUseCaseImpl
import org.koin.core.module.Module
import org.koin.dsl.module


/**
 * Provides a Koin [Module] that configures the [OverlaysManager] module.
 *
 * This function sets up the [OverlaysManager] module with specific implementations for its core components,
 * designed to work as an overlay on top of existing functionality.
 *
 * It defines the following:
 * - `overlaysUseCase`: Uses [ContentCardClient1OverlaysUseCaseImpl] to handle overlays interactions,
 *    retrieving the `OverlaysApi` dependency from the Koin container.
 * - `overlayConfiguration`: Uses [OverlaysConfiguration] with a custom [OverlaysDeepRouterImpl]
 *    that utilizes the `NotificationRouter` from the Koin container.
 *
 * This module is intended to be used in scenarios where the Overlays functionality needs to be
 * integrated as an overlay, potentially interacting with or modifying existing components.
 *
 * @return A Koin [Module] configured for the [OverlaysManager].
 */
fun overlayModule(): Module =
    module {
        overlayModule {
            overlaysUseCase = {
                ContentCardClient1OverlaysUseCaseImpl(getKoin().get<OverlaysApi>())
            }
            overlayConfiguration = {
                OverlaysConfiguration {
                    deepRouter = OverlaysDeepRouterImpl(getKoin().get<NotificationRouter>())

                    //Set externalApis links here
                    externalApis = emptyList()
                }
            }
        }
    }