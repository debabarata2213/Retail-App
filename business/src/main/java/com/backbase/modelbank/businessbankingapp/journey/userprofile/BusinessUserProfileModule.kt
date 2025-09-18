/*
* Created by Backbase R&D B.V. on 17/09/2024.
*/
package com.backbase.modelbank.businessbankingapp.journey.userprofile

import android.app.Application
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.usermanagerapiv2.api.UserProfileManagementApi
import com.backbase.android.dbs.dataproviders.NetworkDBSDataProvider
import com.backbase.android.identity.journey.userprofile.R
import com.backbase.android.identity.journey.userprofile.UserProfileConfiguration
import com.backbase.android.identity.journey.userprofile.UserProfileJourneyScope
import com.backbase.android.identity.journey.userprofile.UserProfileUseCase
import com.backbase.android.identity.journey.userprofile.personalinfo.PersonalInformationScreenConfiguration
import com.backbase.android.identity.journey.userprofile.usecase.UserManagerUserProfileUseCase
import com.backbase.deferredresources.DeferredText
import org.koin.android.ext.koin.androidContext
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

internal fun Module.userProfileModule(block: UserProfileModuleScope.() -> Unit) {
    val dependencies = UserProfileModuleScope().apply(block)

    scope<UserProfileJourneyScope> {
        scoped {
            val uri =
                URI("${apiRoot()}/user-manager")
            UserProfileManagementApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = uri,
                provider = NetworkDBSDataProvider(androidContext()),
                backbase = get()
            )
        }

        scoped(definition = dependencies.journeyConfiguration)
        scoped<UserProfileUseCase>(definition = dependencies.userManagerUserProfileUseCase)
    }
}

internal class UserProfileModuleScope internal constructor() {
    /**
     * This provides necessary configuration for more menu
     */
    lateinit var journeyConfiguration: Definition<UserProfileConfiguration>

    /**
     * The definition for the [UserManagerUserProfileUseCase] to be used within the scope.
     */
    lateinit var userManagerUserProfileUseCase: Definition<UserManagerUserProfileUseCase>

}

internal fun userProfileModule(): Module = module {
    userProfileModule {
        journeyConfiguration = {
            UserProfileConfiguration {
                personalInformationScreenConfiguration = PersonalInformationScreenConfiguration {
                    emailTypeMapping = mapOf(
                        "Personal" to DeferredText.Resource(R.string.identity_userprofile_personalinfo_email_type_personal),
                        "Work" to DeferredText.Resource(R.string.identity_userprofile_personalinfo_email_type_work)
                    )

                    phoneNumberTypeMapping = mapOf(
                        "Home" to DeferredText.Resource(R.string.identity_userprofile_personalinfo_phonenumber_type_home),
                        "Mobile" to DeferredText.Resource(R.string.identity_userprofile_personalinfo_phonenumber_type_mobile),
                        "Work" to DeferredText.Resource(R.string.identity_userprofile_personalinfo_phonenumber_type_work)
                    )
                    visibleSections = { _ ->
                        listOf(
                            PersonalInformationScreenConfiguration.PersonalInformationScreenSection.Title,
                            PersonalInformationScreenConfiguration.PersonalInformationScreenSection.EmailAddress,
                            PersonalInformationScreenConfiguration.PersonalInformationScreenSection.PhoneNumber,
                        )
                    }
                }
            }
        }

        userManagerUserProfileUseCase = {
            UserManagerUserProfileUseCase(
                userProfileManagementApi = get<UserProfileManagementApi>()
            )
        }
    }
}
