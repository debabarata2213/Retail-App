package com.backbase.android.app.apprating

import android.app.Activity
import android.content.Context
import com.google.android.gms.tasks.Task
import com.google.android.play.core.review.ReviewInfo
import com.google.android.play.core.review.ReviewManagerFactory

fun Context.promptInAppReview(appRatingHandler: AppRatingHandler) {
    val reviewManager = ReviewManagerFactory.create(this)
    val request: Task<ReviewInfo> = reviewManager.requestReviewFlow()

    request.addOnCompleteListener { task ->
        if (task.isSuccessful) {
            // We got the ReviewInfo object
            val reviewInfo = task.result
            val flow: Task<Void> = reviewManager.launchReviewFlow(this as Activity, reviewInfo)

            flow.addOnCompleteListener { flowTask ->
                // The review flow has finished, handle the result
                if (flowTask.isSuccessful) {
                    appRatingHandler.appRatingShown()
                    // The review flow completed successfully
                    // You can add additional logic here if needed
                } else {
                    // Handle any error that might have occurred
                }
            }
        } else {
            // There was some issue with fetching ReviewInfo
            // Handle the error appropriately
        }
    }
}

const val APP_REVIEW_KEY = "APP_REVIEW_KEY"

fun monthsToMilliseconds(months: Int): Long {
    val millisPerDay = 24L * 60 * 60 * 1000 // 86,400,000
    val approxDaysPerMonth = 30
    return months * approxDaysPerMonth * millisPerDay
}


