package com.backbase.modelbank.retailbankingapp.journey.dashboard.custom_tiles

import androidx.annotation.DrawableRes
import com.backbase.deferredresources.DeferredText
import dev.drewhamilton.poko.Poko

@Poko
class CustomTileConfiguration private constructor(
    val title: DeferredText,
    val message: DeferredText,
//    @DrawableRes val iconRes: Int?,
    val instanceQualifier: String?
) {
    class Builder {
        var title: DeferredText = DeferredText.Constant("Custom Tile")
        var message: DeferredText = DeferredText.Constant("Hello 👋 This is your custom tile")
        @DrawableRes var iconRes: Int? = null
        var instanceQualifier: String? = null

        fun build() = CustomTileConfiguration(
            title, message,
//            iconRes,
            instanceQualifier
        )
    }
}

@Suppress("FunctionName")
@JvmSynthetic
fun CustomTileConfiguration(block: CustomTileConfiguration.Builder.() -> Unit) =
    CustomTileConfiguration.Builder().apply(block).build()
