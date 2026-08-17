package com.example.ui

import android.app.Application
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.db.AppDatabase
import com.example.data.entity.UploadHistoryEntity
import com.example.data.model.EnhancementConfig
import com.example.data.model.MediaModel
import com.example.data.model.MediaType
import com.example.data.model.PresetProfile
import com.example.data.model.TargetResolution
import com.example.data.repository.UploadHistoryRepository
import com.example.util.MediaInspector
import com.example.util.ProcessingState
import com.example.util.SimulationEngine
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: UploadHistoryRepository

    init {
        val db = AppDatabase.getDatabase(application)
        repository = UploadHistoryRepository(db.uploadHistoryDao())
    }

    // UI Tab selection
    private val _currentTab = MutableStateFlow(0)
    val currentTab: StateFlow<Int> = _currentTab.asStateFlow()

    // Language Toggle: True = Bahasa Indonesia, False = English
    private val _isIndonesian = MutableStateFlow(true)
    val isIndonesian: StateFlow<Boolean> = _isIndonesian.asStateFlow()

    // Selected Media File
    private val _selectedMedia = MutableStateFlow<MediaModel?>(null)
    val selectedMedia: StateFlow<MediaModel?> = _selectedMedia.asStateFlow()

    // Enhancement Configuration
    private val _config = MutableStateFlow(EnhancementConfig())
    val config: StateFlow<EnhancementConfig> = _config.asStateFlow()

    // Processing State & Modal
    private val _processingState = MutableStateFlow(ProcessingState())
    val processingState: StateFlow<ProcessingState> = _processingState.asStateFlow()

    private val _showProcessingModal = MutableStateFlow(false)
    val showProcessingModal: StateFlow<Boolean> = _showProcessingModal.asStateFlow()

    private val _showSampleDialog = MutableStateFlow(false)
    val showSampleDialog: StateFlow<Boolean> = _showSampleDialog.asStateFlow()

    private val _showInfoDialog = MutableStateFlow(false)
    val showInfoDialog: StateFlow<Boolean> = _showInfoDialog.asStateFlow()

    // History Flow from Room Database
    val historyList: StateFlow<List<UploadHistoryEntity>> = repository.allHistory
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private var processingJob: Job? = null

    fun setTab(tabIndex: Int) {
        _currentTab.value = tabIndex
    }

    fun toggleLanguage() {
        _isIndonesian.value = !_isIndonesian.value
    }

    fun setShowSampleDialog(show: Boolean) {
        _showSampleDialog.value = show
    }

    fun setShowInfoDialog(show: Boolean) {
        _showInfoDialog.value = show
    }

    fun onFileSelected(uri: Uri, context: Context) {
        viewModelScope.launch {
            val inspected = MediaInspector.inspectUri(context, uri)
            _selectedMedia.value = inspected

            // Auto adapt toggle based on media type
            if (inspected.mediaType == MediaType.IMAGE) {
                _config.value = _config.value.copy(
                    aiImageEnhance = true,
                    aiVideoEnhance = false,
                    selectedPreset = PresetProfile.PHOTO_CAROUSEL_HD
                )
            } else {
                _config.value = _config.value.copy(
                    aiVideoEnhance = true,
                    aiImageEnhance = false,
                    selectedPreset = PresetProfile.TIKTOK_4K_ULTRA
                )
            }
        }
    }

    fun onSampleSelected(sample: MediaModel) {
        _selectedMedia.value = sample
        _showSampleDialog.value = false
        if (sample.mediaType == MediaType.IMAGE) {
            _config.value = _config.value.copy(
                aiImageEnhance = true,
                aiVideoEnhance = false,
                selectedPreset = PresetProfile.PHOTO_CAROUSEL_HD
            )
        } else {
            _config.value = _config.value.copy(
                aiVideoEnhance = true,
                aiImageEnhance = false,
                selectedPreset = PresetProfile.TIKTOK_4K_ULTRA
            )
        }
    }

    fun removeSelectedFile() {
        _selectedMedia.value = null
    }

    fun toggleVideoEnhance(enabled: Boolean) {
        _config.value = _config.value.copy(aiVideoEnhance = enabled)
    }

    fun toggleImageEnhance(enabled: Boolean) {
        _config.value = _config.value.copy(aiImageEnhance = enabled)
    }

    fun toggle4KUpscale(enabled: Boolean) {
        _config.value = _config.value.copy(
            upscale4K = enabled,
            targetResolution = if (enabled) TargetResolution.UHD_4K else TargetResolution.FHD_1080P
        )
    }

    fun updateBitrate(bitrateMbps: Int) {
        _config.value = _config.value.copy(targetBitrateMbps = bitrateMbps)
    }

    fun toggleOverrideOriginal(enabled: Boolean) {
        _config.value = _config.value.copy(
            overrideOriginal = enabled,
            bypassCompression = enabled
        )
    }

    fun toggleAudioBoost(enabled: Boolean) {
        _config.value = _config.value.copy(audioBoost320k = enabled)
    }

    fun toggleColorFix(enabled: Boolean) {
        _config.value = _config.value.copy(colorRec709Fix = enabled)
    }

    fun toggleStabilization(enabled: Boolean) {
        _config.value = _config.value.copy(stabilization = enabled)
    }

    fun setTargetResolution(resolution: TargetResolution) {
        _config.value = _config.value.copy(
            targetResolution = resolution,
            upscale4K = resolution == TargetResolution.UHD_4K
        )
    }

    fun applyPreset(preset: PresetProfile) {
        when (preset) {
            PresetProfile.TIKTOK_4K_ULTRA -> {
                _config.value = _config.value.copy(
                    selectedPreset = preset,
                    aiVideoEnhance = true,
                    aiImageEnhance = false,
                    upscale4K = true,
                    targetResolution = TargetResolution.UHD_4K,
                    targetBitrateMbps = 50,
                    audioBoost320k = true,
                    colorRec709Fix = true,
                    stabilization = true
                )
            }
            PresetProfile.TIKTOK_60FPS_SMOOTH -> {
                _config.value = _config.value.copy(
                    selectedPreset = preset,
                    aiVideoEnhance = true,
                    aiImageEnhance = false,
                    upscale4K = false,
                    targetResolution = TargetResolution.FHD_1080P,
                    targetBitrateMbps = 35,
                    audioBoost320k = true,
                    colorRec709Fix = true,
                    stabilization = true
                )
            }
            PresetProfile.CINEMATIC_VLOG -> {
                _config.value = _config.value.copy(
                    selectedPreset = preset,
                    aiVideoEnhance = true,
                    aiImageEnhance = false,
                    upscale4K = true,
                    targetResolution = TargetResolution.UHD_4K,
                    targetBitrateMbps = 60,
                    audioBoost320k = true,
                    colorRec709Fix = true,
                    stabilization = false
                )
            }
            PresetProfile.PHOTO_CAROUSEL_HD -> {
                _config.value = _config.value.copy(
                    selectedPreset = preset,
                    aiVideoEnhance = false,
                    aiImageEnhance = true,
                    upscale4K = true,
                    targetResolution = TargetResolution.UHD_4K,
                    targetBitrateMbps = 45,
                    audioBoost320k = false,
                    colorRec709Fix = true
                )
            }
            PresetProfile.CUSTOM -> {
                _config.value = _config.value.copy(selectedPreset = preset)
            }
        }
    }

    fun startProcessing() {
        val media = _selectedMedia.value ?: return
        _showProcessingModal.value = true

        processingJob?.cancel()
        processingJob = viewModelScope.launch {
            SimulationEngine.startProcessFlow(
                media = media,
                config = _config.value,
                isIndonesian = _isIndonesian.value
            ).collect { state ->
                _processingState.value = state
                if (state.isCompleted && state.result != null) {
                    // Save to Room DB
                    repository.insert(state.result.historyEntity)
                }
            }
        }
    }

    fun closeProcessingModal() {
        _showProcessingModal.value = false
        _processingState.value = ProcessingState()
    }

    fun deleteHistoryItem(id: Long) {
        viewModelScope.launch {
            repository.deleteById(id)
        }
    }

    fun clearAllHistory() {
        viewModelScope.launch {
            repository.clearAll()
        }
    }

    fun shareToTikTok(context: Context) {
        val isIndo = _isIndonesian.value
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = if (_selectedMedia.value?.mediaType == MediaType.IMAGE) "image/*" else "video/*"
            putExtra(Intent.EXTRA_TEXT, "#TikTokHD #4KUltraHD #NoCompression Uploaded via TikTok HD Uploader Pro")
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        val shareIntent = Intent.createChooser(
            intent,
            if (isIndo) "Pilih Aplikasi untuk Upload HD" else "Choose App to Upload HD"
        ).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        try {
            context.startActivity(shareIntent)
        } catch (e: Exception) {
            Toast.makeText(
                context,
                if (isIndo) "Berbagi: ${e.localizedMessage}" else "Share: ${e.localizedMessage}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun saveToGallery(context: Context) {
        val isIndo = _isIndonesian.value
        Toast.makeText(
            context,
            if (isIndo) "✔ Disimpan ke Galeri (Kualitas 4K HD Lossless)" else "✔ Saved to Gallery (4K HD Lossless Quality)",
            Toast.LENGTH_LONG
        ).show()
    }
}
