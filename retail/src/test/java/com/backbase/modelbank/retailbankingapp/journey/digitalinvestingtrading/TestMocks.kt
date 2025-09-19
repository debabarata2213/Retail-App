package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import com.backbase.android.wealth.common.extensions.empty
import com.backbase.android.wealth.common.models.Amount
import com.backbase.android.wealth.common.models.PerformanceInfo
import com.backbase.android.wealth.journey.diDashboard.models.PortfolioAllocationCombinedInfo
import com.backbase.android.wealth.journey.diDashboard.models.PortfolioProduct
import com.backbase.android.wealth.journey.diDashboard.models.PortfolioStatus
import com.backbase.android.wealth.journey.diDashboard.models.ProductType
import com.backbase.android.wealth.journey.digitalinvesting.models.OrderInfo
import com.backbase.android.wealth.journey.digitalinvesting.models.OrderInstrument
import com.backbase.android.wealth.journey.digitalinvesting.models.OrderStatus548
import com.backbase.android.wealth.journey.digitalinvesting.models.OrderTradeDirection
import com.backbase.android.wealth.journey.digitalinvesting.models.OrderType
import com.backbase.android.wealth.journey.digitalinvesting.models.PositionItem
import com.backbase.android.wealth.journey.digitalinvesting.models.WealthInstrumentDetails
import com.backbase.android.wealth.journey.digitalinvesting.models.WealthInstrumentInfo
import java.math.BigDecimal
import java.time.OffsetDateTime
import java.util.Currency
import java.util.UUID

internal fun createInstrument(id: String = "Test id"): WealthInstrumentInfo {
    return WealthInstrumentInfo(
        id = id,
        name = "Apple, Inc.",
        ticker = "APPL",
        exchangeMarket = "NASDAQ",
        iconUrl = "https://google.com",
        pricePerformance = PerformanceInfo(
            amount = Amount {
                value = 130.46
                currency = Currency.getInstance("USD")
            },
            performancePercent = -1.01
        )
    )
}

internal fun createWealthOrderInfo(
    orderId: UUID
): OrderInfo {
    return OrderInfo(
        id = orderId,
        createdAt = OffsetDateTime.now(),
        type = OrderType.MarketOrder,
        tradeDirection = OrderTradeDirection.Buy,
        status = OrderStatus548.Pending,
        instrument = createOrderInstrument(UUID.randomUUID()),
        amount = Amount { },
        sharesQuantity = BigDecimal.ZERO,
        completed = OffsetDateTime.now(),
        updatedAt = OffsetDateTime.now()
    )
}

private fun createOrderInstrument(id: UUID) = OrderInstrument(
    id,
    "",
    "",
    icon = null
)

internal fun createPositionItem(): PositionItem {
    return PositionItem(
        valuationDatetime = OffsetDateTime.now().minusDays(1),
        lastUpdate = OffsetDateTime.now(),
        asset = createInstrumentDetails(),
        shares = 0.1,
        price = Amount{},
        value = Amount{},
        earnings = Amount{},
        dailyPl = Amount{},
        currency = "USD",
        assetCurrency = "EUR",
        positionReturn = 0.1,
        unrealisedPl = 0.5,
        realisedPl = 0.6,
        avgEntryPrice = 0.24
    )
}

internal fun createInstrumentDetails(id: UUID = UUID.randomUUID()): WealthInstrumentDetails {
    return WealthInstrumentDetails(
        uuid = id,
        name = String.empty,
        isin = String.empty,
        ticker = String.empty,
        categories = emptyList()
    )
}

internal fun createPortfolio(id: UUID = UUID.randomUUID()): PortfolioAllocationCombinedInfo {
    return PortfolioAllocationCombinedInfo(
        id = id,
        name = "Test Portfolio",
        portfolioType = "Test Type",
        product = PortfolioProduct(
            uuid = UUID.randomUUID(),
            productType = ProductType.SelfTrading,
            adviceEngine = "Test Engine",
        ),
        riskLevel = 1,
        timeHorizon = 10,
        status = PortfolioStatus.ACTIVE,
        created = OffsetDateTime.now(),
        client = null,
        clients = emptyList(),
        currency = "EUR",
        adviceEngine = "Advice Engine",
        cashActive = BigDecimal.valueOf(10.00),
        balance = BigDecimal.valueOf(20.00),
        invested = BigDecimal.valueOf(30.00),
        earnings = BigDecimal.valueOf(40.00),
        valuationDatetime = OffsetDateTime.now(),
        tradeTotal = BigDecimal.valueOf(50.00),
        cashAvailable = BigDecimal.valueOf(60.00),
        performance = BigDecimal.valueOf(70.00),
        extraData = emptyMap(),
    )
}