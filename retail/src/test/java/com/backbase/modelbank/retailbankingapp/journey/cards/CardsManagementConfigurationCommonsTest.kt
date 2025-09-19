package com.backbase.modelbank.retailbankingapp.journey.cards

import com.backbase.android.retail.journey.cardsmanagement.dtos.CardProduct
import com.backbase.android.retail.journey.cardsmanagement.newcard.productlist.NewCardProductListUiDataMapper
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.R
import io.mockk.mockk
import org.junit.Assert.assertEquals
import org.junit.Test
import com.backbase.android.design.R as DesignSystem

internal class CardsManagementConfigurationCommonsTest {

    @Test
    fun `getCardsManagementConfigurationForPrototype should return correct configuration`() {
        val configuration = getCardsManagementConfigurationForPrototype()

        // Assert CardDetailsScreenConfiguration
        assertEquals(
            DeferredDrawable.Attribute(DesignSystem.attr.iconAdd),
            configuration.cardDetailsScreen.orderNewCardIcon
        )
        assert(configuration.cardDetailsScreen.showAddedToWalletPredicate(mockk()))

        // Assert NewCardProductListScreenConfiguration
        val uiDataMapper = configuration.newCardProductListScreen.uiDataMapper
        testCardProductUiDataMapper(
            uiDataMapper,
            "Multi-Use",
            false,
            R.string.card_product_multi_use_title,
            R.string.card_product_multi_use_description,
            R.drawable.multi_use_virtual
        )
        testCardProductUiDataMapper(
            uiDataMapper,
            "Single-Use",
            false,
            R.string.card_product_single_use_title,
            R.string.card_product_single_use_description,
            R.drawable.single_use_virtual
        )
        testCardProductUiDataMapper(
            uiDataMapper,
            "Backbase Standard",
            false,
            R.string.card_product_standard_title,
            R.string.card_product_standard_description,
            R.drawable.backbase_standard
        )
        testCardProductUiDataMapper(
            uiDataMapper,
            "Backbase Green",
            false,
            R.string.card_product_green_title,
            R.string.card_product_green_description,
            R.drawable.backbase_green
        )
        testCardProductUiDataMapper(
            uiDataMapper,
            "Backbase Gold",
            false,
            R.string.card_product_gold_title,
            R.string.card_product_gold_description,
            R.drawable.backbase_gold
        )
        testCardProductUiDataMapper(
            uiDataMapper,
            "Test Card",
            false,
            null,
            null,
            null,
            "Test Card virtual"
        )
        testCardProductUiDataMapper(
            uiDataMapper,
            "Test Card physical",
            true,
            null,
            null,
            null,
            "Test Card physical"
        )
    }

    private fun testCardProductUiDataMapper(
        uiDataMapper: NewCardProductListUiDataMapper,
        name: String,
        isPhysical: Boolean,
        expectedTitleRes: Int?,
        expectedDescriptionRes: Int?,
        expectedImageRes: Int?,
        expectedConstantTitle: String? = null
    ) {
        val cardProduct = mockCardProduct("61", name, if (isPhysical) "physical" else "virtual")
        val title = uiDataMapper.cardProductTitle(cardProduct)
        val description = uiDataMapper.cardProductDescription(cardProduct)
        val image = uiDataMapper.cardProductImage(cardProduct)

        if (expectedTitleRes != null) {
            assertEquals(DeferredText.Resource(expectedTitleRes), title)
        } else if (expectedConstantTitle != null) {
            assertEquals(DeferredText.Constant(expectedConstantTitle), title)
        } else {
            assertEquals(null, title)
        }

        if (expectedDescriptionRes != null) {
            assertEquals(DeferredText.Resource(expectedDescriptionRes), description)
        } else {
            assertEquals(null, description)
        }

        if (expectedImageRes != null) {
            assertEquals(DeferredDrawable.Resource(expectedImageRes), image)
        } else {
            assertEquals(null, image)
        }
    }

    private fun mockCardProduct(
        id: String = "",
        name: String = "",
        instrument: String = ""
    ): CardProduct {
        return CardProduct {
            this.id = id
            this.name = name
            this.instrument = instrument
        }
    }
}
