package com.github.rooneyandshadows.lightbulb.commons.utils

import android.content.Context
import android.content.pm.PackageManager
import androidx.activity.result.ActivityResultCaller
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts

class PermissionUtils {
    companion object {
        @JvmStatic
        private fun checkPermissions(context: Context, vararg permissions: String): Boolean {
            return permissions.all { checkPermission(context, it) }
        }

        @JvmStatic
        private fun checkPermission(context: Context, permission: String): Boolean {
            return context.checkCallingOrSelfPermission(permission) == PackageManager.PERMISSION_GRANTED
        }

        @JvmStatic
        fun registerSinglePermissionLauncher(
            caller: ActivityResultCaller,
            onResult: (granted: Boolean) -> Unit
        ): ActivityResultLauncher<String> {
            return caller.registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
                onResult(isGranted)
            }
        }

        @JvmStatic
        fun registerMultiplePermissionsLauncher(
            caller: ActivityResultCaller,
            onResult: (granted: Boolean) -> Unit
        ): ActivityResultLauncher<Array<String>> {
            return caller.registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { result ->
                val allGranted = result.values.all { it }
                onResult(allGranted)
            }
        }

        @JvmStatic
        fun launch(launcher: ActivityResultLauncher<String>, permission: String) {
            launcher.launch(permission)
        }

        @JvmStatic
        fun launch(launcher: ActivityResultLauncher<Array<String>>, permissions: Array<String>) {
            launcher.launch(permissions)
        }
    }

    @FunctionalInterface
    interface PermissionCallback {
        fun onResult(granted: Boolean)
    }
}
