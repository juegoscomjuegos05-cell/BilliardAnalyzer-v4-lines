package com.billiardlines.pro.viewmodel

import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.Settings
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.billiardlines.pro.service.OverlayService
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()

    private var mediaProjectionResultCode = 0
    private var mediaProjectionData: Intent? = null

    init {
        refreshPermissions()
    }

    fun refreshPermissions() {
        val hasOverlay = Settings.canDrawOverlays(context)
        val hasNotif = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                context,
                android.Manifest.permission.POST_NOTIFICATIONS
            ) == android.content.pm.PackageManager.PERMISSION_GRANTED
        } else true
        val hasMedia = mediaProjectionData != null

        _uiState.update {
            it.copy(
                hasOverlay = hasOverlay,
                hasNotification = hasNotif,
                hasMediaProjection = hasMedia
            )
        }
    }

    fun setMediaProjectionData(code: Int, data: Intent) {
        mediaProjectionResultCode = code
        mediaProjectionData = data
        refreshPermissions()
    }

    fun startGameAndAnalysis() {
        viewModelScope.launch {
            val packageName = "com.miniclip.eightballpool"
            try {
                val launchIntent = context.packageManager.getLaunchIntentForPackage(packageName)
                launchIntent?.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(launchIntent)
            } catch (e: Exception) {
                // El juego no está instalado
            }

            val serviceIntent = Intent(context, OverlayService::class.java).apply {
                putExtra("resultCode", mediaProjectionResultCode)
                putExtra("data", mediaProjectionData)
            }
            ContextCompat.startForegroundService(context, serviceIntent)
        }
    }
}

data class UiState(
    val hasOverlay: Boolean = false,
    val hasNotification: Boolean = false,
    val hasMediaProjection: Boolean = false
) {
    val allPermissionsGranted get() = hasOverlay && hasNotification && hasMediaProjection
}
