package com.abdullahs.qrscanifier.app.utils.helpers

import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import android.util.Log
import com.google.android.play.core.appupdate.AppUpdateInfo
import com.google.android.play.core.appupdate.AppUpdateManager
import com.google.android.play.core.appupdate.AppUpdateOptions
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.UpdateAvailability

/**
 * Helper utilities for triggering Google Play in-app updates.
 */
object InAppUpdateHelper {

    private const val TAG = "InAppUpdateHelper"

    /**
     * Checks for an available update and starts the immediate update flow when possible.
     */
    fun performUpdate(
        appUpdateManager: AppUpdateManager,
        updateResultLauncher: ActivityResultLauncher<IntentSenderRequest>,
    ) {
        appUpdateManager.appUpdateInfo
            .addOnSuccessListener { appUpdateInfo ->
                when (appUpdateInfo.updateAvailability()) {
                    UpdateAvailability.UPDATE_AVAILABLE -> {
                        if (appUpdateInfo.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE)) {
                            launchImmediateUpdate(appUpdateManager, appUpdateInfo, updateResultLauncher)
                        }
                    }

                    UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS -> {
                        launchImmediateUpdate(appUpdateManager, appUpdateInfo, updateResultLauncher)
                    }

                    else -> Unit
                }
            }
            .addOnFailureListener { throwable ->
                Log.e(TAG, "Failed to check for in-app update", throwable)
            }
    }

    private fun launchImmediateUpdate(
        appUpdateManager: AppUpdateManager,
        appUpdateInfo: AppUpdateInfo,
        launcher: ActivityResultLauncher<IntentSenderRequest>,
    ) {
        val options = AppUpdateOptions.newBuilder(AppUpdateType.IMMEDIATE).build()
        runCatching {
            appUpdateManager.startUpdateFlowForResult(appUpdateInfo, launcher, options)
        }.onFailure { throwable ->
            Log.e(TAG, "Failed to start in-app update flow", throwable)
        }
    }
}
