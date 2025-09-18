/*
* Created by Backbase R&D B.V. on 21/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.retail.journey.cardsmanagement.CardsManagementConfiguration
import com.backbase.android.retail.journey.cardsmanagement.dtos.CardProduct
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R

fun getCardsManagementConfigurationForPrototype() = CardsManagementConfiguration.Builder().apply {
    newCardProductListScreen = newCardProductListScreen.buildUpon {
        uiDataMapper = newCardProductListScreen.uiDataMapper.buildUpon {
            cardProductTitle = { it.getLocalCardProductTitle() }
            cardProductDescription = { it.getLocalCardProductDescription() }
            cardProductImage = { it.getLocalCardProductImage() }
        }
    }
}

private fun CardProduct.getLocalCardProductTitle() = when {
    this.isMultiUseCard() -> DeferredText.Resource(R.string.card_product_multi_use_title)
    this.isSingleUseCard() -> DeferredText.Resource(R.string.card_product_single_use_title)
    this.isStandardCard() -> DeferredText.Resource(R.string.card_product_standard_title)
    this.isGreenCard() -> DeferredText.Resource(R.string.card_product_green_title)
    this.isGoldCard() -> DeferredText.Resource(R.string.card_product_gold_title)
    this.isJuniorCard() -> DeferredText.Resource(R.string.card_product_junior_title)
    else -> DeferredText.Constant(if (this.isPhysical()) this.name else "${this.name} ${this.instrument.lowercase()}")
}
private fun CardProduct.getLocalCardProductDescription() = when {
    this.isMultiUseCard() -> DeferredText.Resource(R.string.card_product_multi_use_description)
    this.isSingleUseCard() -> DeferredText.Resource(R.string.card_product_single_use_description)
    this.isStandardCard() -> DeferredText.Resource(R.string.card_product_standard_description)
    this.isGreenCard() -> DeferredText.Resource(R.string.card_product_green_description)
    this.isGoldCard() -> DeferredText.Resource(R.string.card_product_gold_description)
    this.isJuniorCard() -> DeferredText.Resource(R.string.card_product_junior_description)
    else -> null
}
private fun CardProduct.getLocalCardProductImage() = when {
    this.isMultiUseCard() -> DeferredDrawable.Resource(R.drawable.multi_use_virtual)
    this.isSingleUseCard() -> DeferredDrawable.Resource(R.drawable.single_use_virtual)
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
private fun CardProduct.isJuniorCard() = this.name.equals("Backbase Junior", true)

private fun CardProduct.isPhysical() = this.instrument.equals("physical", true)
