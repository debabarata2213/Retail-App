package com.backbase.modelbank.businessbankingapp.feature_filter

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

internal class BottomMenuViewModel : ViewModel() {

    private val _allowedFeaturesUpdate = MutableStateFlow(false)
    val allowedFeatures = _allowedFeaturesUpdate.asStateFlow()

    fun updateAllowedFeatures(isAllowedFeaturesUpdated: Boolean = false) {
        _allowedFeaturesUpdate.value = isAllowedFeaturesUpdated
    }

}