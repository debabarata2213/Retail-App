/*
* Created by Backbase R&D B.V. on 23/09/2024.
*/
package com.backbase.modelbank.businessbankingapp.journey.cards

import com.backbase.android.retail.journey.cardsmanagement.CardsManagementConfiguration
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenConfigurationBuilder
import com.backbase.android.retail.journey.cardsmanagement.dtos.CardProduct
import com.backbase.deferredresources.DeferredBoolean
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.businessbankingapp.R

fun getCardsManagementConfiguration() = CardsManagementConfiguration {
    newCardProductListScreen = newCardProductListScreen.buildUpon {
        uiDataMapper = newCardProductListScreen.uiDataMapper.buildUpon {
            cardProductTitle = { it.getLocalCardProductTitle() }
            cardProductDescription = { it.getLocalCardProductDescription() }
            cardProductImage = { it.getLocalCardProductImage() }
        }
    }
    cardDetailsScreen = CardDetailsScreenConfigurationBuilder {
        isCardQuickOptionsEnabled = DeferredBoolean.Constant(false)
    }
}

private fun CardProduct.getLocalCardProductTitle() = when {
    this.isMultiUseCard() -> DeferredText.Resource(R.string.bb_card_product_multi_use_title)
    this.isSingleUseCard() -> DeferredText.Resource(R.string.bb_card_product_single_use_title)
    this.isStandardCard() -> DeferredText.Resource(R.string.bb_card_product_standard_title)
    this.isGreenCard() -> DeferredText.Resource(R.string.bb_card_product_green_title)
    this.isGoldCard() -> DeferredText.Resource(R.string.bb_card_product_gold_title)
    else -> DeferredText.Constant(if (this.isPhysical()) this.name else "${this.name} ${this.instrument.lowercase()}")
}
private fun CardProduct.getLocalCardProductDescription() = when {
    this.isMultiUseCard() -> DeferredText.Resource(R.string.bb_card_product_multi_use_description)
    this.isSingleUseCard() -> DeferredText.Resource(R.string.bb_card_product_single_use_description)
    this.isStandardCard() -> DeferredText.Resource(R.string.bb_card_product_standard_description)
    this.isGreenCard() -> DeferredText.Resource(R.string.bb_card_product_green_description)
    this.isGoldCard() -> DeferredText.Resource(R.string.bb_card_product_gold_description)
    else -> null
}
private fun CardProduct.getLocalCardProductImage() = when {
    this.isMultiUseCard() -> DeferredDrawable.Resource(R.drawable.bb_multi_use_virtual)
    this.isSingleUseCard() -> DeferredDrawable.Resource(R.drawable.bb_single_use_virtual)
    this.isStandardCard() -> DeferredDrawable.Resource(R.drawable.backbase_standard)
    this.isGreenCard() -> DeferredDrawable.Resource(R.drawable.backbase_green)
    this.isGoldCard() -> DeferredDrawable.Resource(R.drawable.backbase_gold)
    else -> null
}
private fun CardProduct.isMultiUseCard() = this.name.equals("Multi-Use", true)
private fun CardProduct.isSingleUseCard() = this.name.equals("Single-Use", true)
private fun CardProduct.isStandardCard() = this.name.equals("Backbase Standard", true)
private fun CardProduct.isGreenCard() = this.name.equals("Backbase Green", true)
private fun CardProduct.isGoldCard() = this.name.equals("Backbase Gold", true)

private fun CardProduct.isPhysical() = this.instrument.equals("physical", true)
