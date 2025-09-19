package com.backbase.android.uitest.screen.remotedepositcapture

import android.app.Activity.RESULT_OK
import android.content.Intent
import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.fragment.app.Fragment
import com.backbase.android.retail.journey.rdc.DepositImageCaptureAction
import com.backbase.android.retail.journey.rdc.model.view.DepositImageSide
import com.backbase.android.uitest.screen.R
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/**
 * Emulated Image Capture Action for `RDC Journey`. It provides hardcoded check images and it is used for test purpose
 */

class EmulatedImageCaptureAction : DepositImageCaptureAction {

    override fun Fragment.navigate(depositImageSide: DepositImageSide): DepositImageCaptureAction.ActionResult {
        showFakeImageCaptureDialog(depositImageSide)
        return DepositImageCaptureAction.ActionResult.SaveImage(
            depositImageSide.getRequestCode()
        ) { intent ->
            requireNotNull(intent)
            DepositImageCaptureAction.ExtractImageResult.Success(
                intent.getParcelableExtra<Bitmap>(EXTRA_DATA)!!,
                intent.getParcelableExtra(EXTRA_CROPPED_IMAGE_DATA) as Bitmap?
            )
        }
    }

    private fun Fragment.showFakeImageCaptureDialog(depositImageSide: DepositImageSide) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Select $depositImageSide image")
            .setItems(CHECK_ITEMS) { dialog, which ->
                onActivityResult(
                    depositImageSide.getRequestCode(),
                    RESULT_OK,
                    getImageIntent(which, depositImageSide)
                )
                dialog.dismiss()
            }
            .show()
    }

    private fun DepositImageSide.getRequestCode() = when (this) {
        DepositImageSide.Front -> REQUEST_CODE_FRONT
        DepositImageSide.Back -> REQUEST_CODE_BACK
    }

    private fun Fragment.getImageIntent(selection: Int, depositImageSide: DepositImageSide) =
        Intent().apply {
            putExtra(
                EXTRA_DATA, when (selection) {
                    0 -> getBitmapFromPair(resources, depositImageSide, VERIFIED_CHECK_IMAGE)
                    1 -> getBitmapFromPair(resources, depositImageSide, UNVERIFIED_CHECK_IMAGE)
                    2 -> getBitmapFromPair(resources, depositImageSide, REJECTED_CHECK_IMAGE)
                    3 -> getBitmapFromPair(resources, depositImageSide, THREE_USD_CHECK_IMAGE)
                    4 -> getBitmapFromPair(resources, depositImageSide, FOUR_USD_CHECK_IMAGE)
                    5 -> getBitmapFromPair(resources, depositImageSide, FIVE_USD_CHECK_IMAGE)
                    6 -> getBitmapFromPair(resources, depositImageSide, SIX_USD_CHECK_IMAGE)
                    7 -> getBitmapFromPair(resources, depositImageSide, TWENTY_USD_CHECK_IMAGE)
                    else -> throw IllegalStateException("You need a damn image for your new check option!")
                }
            )

            putExtra(
                EXTRA_CROPPED_IMAGE_DATA, when (selection) {
                    0 -> getBitmapFromPair(
                        resources,
                        depositImageSide,
                        VERIFIED_CHECK_IMAGE_CROPPED
                    )

                    1 -> getBitmapFromPair(
                        resources,
                        depositImageSide,
                        UNVERIFIED_CHECK_IMAGE_CROPPED
                    )

                    2 -> getBitmapFromPair(
                        resources,
                        depositImageSide,
                        REJECTED_CHECK_IMAGE_CROPPED
                    )

                    else -> null
                }
            )
        }

    private fun getBitmapFromPair(
        resources: Resources,
        depositImageSide: DepositImageSide,
        depositImagePair: Pair<Int, Int>
    ): Bitmap {
        return when (depositImageSide) {
            DepositImageSide.Front ->
                BitmapFactory.decodeResource(resources, depositImagePair.first, IMAGE_OPTIONS)

            DepositImageSide.Back ->
                BitmapFactory.decodeResource(resources, depositImagePair.second, IMAGE_OPTIONS)
        }
    }

    private companion object {
        private const val REQUEST_CODE_FRONT = 1234
        private const val REQUEST_CODE_BACK = 2345
        private const val EXTRA_DATA = "data"
        private const val EXTRA_CROPPED_IMAGE_DATA = "cropped_image_data"

        val CHECK_ITEMS = arrayOf(
            "Verified check",
            "Unverified check",
            "Rejected check",
            "$3 Check",
            "$4 Check",
            "$5.55 Check",
            "$6.65 Check",
            "$20 Check"
        )

        private val IMAGE_OPTIONS = BitmapFactory.Options().apply {
            inSampleSize = 4
        }

        private val VERIFIED_CHECK_IMAGE: Pair<Int, Int> =
            Pair(R.drawable.rdc_verified_check_front_1, R.drawable.rdc_verified_check_back_1)

        private val VERIFIED_CHECK_IMAGE_CROPPED: Pair<Int, Int> =
            Pair(
                R.drawable.rdc_verified_check_front_cropped_1,
                R.drawable.rdc_verified_check_back_cropped_1
            )

        private val UNVERIFIED_CHECK_IMAGE: Pair<Int, Int> =
            Pair(R.drawable.rdc_unverified_check_front_1, R.drawable.rdc_unverified_check_back_1)

        private val UNVERIFIED_CHECK_IMAGE_CROPPED: Pair<Int, Int> =
            Pair(
                R.drawable.rdc_unverified_check_front_cropped_1,
                R.drawable.rdc_unverified_check_back_cropped_1
            )

        private val REJECTED_CHECK_IMAGE: Pair<Int, Int> =
            Pair(R.drawable.rdc_rejected_check_front_1, R.drawable.rdc_rejected_check_back_1)

        private val REJECTED_CHECK_IMAGE_CROPPED: Pair<Int, Int> =
            Pair(
                R.drawable.rdc_rejected_check_front_cropped_1,
                R.drawable.rdc_rejected_check_back_cropped_1
            )

        private val THREE_USD_CHECK_IMAGE: Pair<Int, Int> =
            Pair(R.drawable.rdc_check_3_00_f, R.drawable.rdc_check_3_00_r)

        private val FOUR_USD_CHECK_IMAGE: Pair<Int, Int> =
            Pair(R.drawable.rdc_check_4f, R.drawable.rdc_check_4r)

        private val FIVE_USD_CHECK_IMAGE: Pair<Int, Int> =
            Pair(R.drawable.rdc_check_5_55_f, R.drawable.rdc_check_5_55_r)

        private val SIX_USD_CHECK_IMAGE: Pair<Int, Int> =
            Pair(R.drawable.rdc_check_6_65_f, R.drawable.rdc_check_6_65_r)

        private val TWENTY_USD_CHECK_IMAGE: Pair<Int, Int> =
            Pair(R.drawable.rdc_check_20_f, R.drawable.rdc_check_20_r)
    }
}