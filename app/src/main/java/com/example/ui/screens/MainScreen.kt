package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.MainViewModel
import com.example.ui.components.HeaderSection
import com.example.ui.components.InfoGuideDialog
import com.example.ui.components.ProcessingModalDialog
import com.example.ui.components.SampleMediaDialog
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TikTokBorder
import com.example.ui.theme.TikTokCardDark
import com.example.ui.theme.TikTokCyan
import com.example.ui.theme.TikTokDark
import com.example.ui.theme.TikTokPink

@Composable
fun MainScreen(viewModel: MainViewModel) {
    val context = LocalContext.current

    val currentTab by viewModel.currentTab.collectAsStateWithLifecycle()
    val isIndonesian by viewModel.isIndonesian.collectAsStateWithLifecycle()
    val selectedMedia by viewModel.selectedMedia.collectAsStateWithLifecycle()
    val config by viewModel.config.collectAsStateWithLifecycle()
    val processingState by viewModel.processingState.collectAsStateWithLifecycle()
    val showProcessingModal by viewModel.showProcessingModal.collectAsStateWithLifecycle()
    val showSampleDialog by viewModel.showSampleDialog.collectAsStateWithLifecycle()
    val showInfoDialog by viewModel.showInfoDialog.collectAsStateWithLifecycle()
    val historyList by viewModel.historyList.collectAsStateWithLifecycle()

    // Android 13+ Photo Picker / Media Picker
    val mediaPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            viewModel.onFileSelected(uri, context)
        }
    }

    // Fallback GetContent for broad support
    val genericPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            viewModel.onFileSelected(uri, context)
        }
    }

    fun openPicker() {
        try {
            mediaPickerLauncher.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageAndVideo)
            )
        } catch (e: Exception) {
            genericPickerLauncher.launch("*/*")
        }
    }

    Scaffold(
        topBar = {
            HeaderSection(
                isIndonesian = isIndonesian,
                onToggleLanguage = { viewModel.toggleLanguage() },
                onOpenInfo = { viewModel.setShowInfoDialog(true) }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = TikTokCardDark,
                contentColor = TextPrimary,
                modifier = Modifier
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .border(1.dp, TikTokBorder, RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            ) {
                // Tab 0: Studio Upload
                NavigationBarItem(
                    selected = currentTab == 0,
                    onClick = { viewModel.setTab(0) },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.CloudUpload,
                            contentDescription = "Studio Upload",
                            modifier = Modifier.size(22.dp)
                        )
                    },
                    label = {
                        Text(
                            text = if (isIndonesian) "Studio HD" else "HD Studio",
                            fontSize = 11.sp,
                            fontWeight = if (currentTab == 0) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = TikTokPink,
                        selectedTextColor = TikTokPink,
                        indicatorColor = Color(0xFF2C1522),
                        unselectedIconColor = TextMuted,
                        unselectedTextColor = TextMuted
                    ),
                    modifier = Modifier.testTag("nav_tab_studio")
                )

                // Tab 1: Vault / History
                NavigationBarItem(
                    selected = currentTab == 1,
                    onClick = { viewModel.setTab(1) },
                    icon = {
                        Icon(
                            imageVector = if (currentTab == 1) Icons.Default.History else Icons.Outlined.History,
                            contentDescription = "Vault",
                            modifier = Modifier.size(22.dp)
                        )
                    },
                    label = {
                        Text(
                            text = if (isIndonesian) "Riwayat" else "Vault",
                            fontSize = 11.sp,
                            fontWeight = if (currentTab == 1) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = TikTokCyan,
                        selectedTextColor = TikTokCyan,
                        indicatorColor = Color(0xFF0C2430),
                        unselectedIconColor = TextMuted,
                        unselectedTextColor = TextMuted
                    ),
                    modifier = Modifier.testTag("nav_tab_history")
                )

                // Tab 2: Guide / Tips
                NavigationBarItem(
                    selected = currentTab == 2,
                    onClick = { viewModel.setTab(2) },
                    icon = {
                        Icon(
                            imageVector = if (currentTab == 2) Icons.Default.Lightbulb else Icons.Outlined.Lightbulb,
                            contentDescription = "Guide",
                            modifier = Modifier.size(22.dp)
                        )
                    },
                    label = {
                        Text(
                            text = if (isIndonesian) "Panduan" else "Guide",
                            fontSize = 11.sp,
                            fontWeight = if (currentTab == 2) FontWeight.Bold else FontWeight.Normal
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFFFB300),
                        selectedTextColor = Color(0xFFFFB300),
                        indicatorColor = Color(0xFF2E2210),
                        unselectedIconColor = TextMuted,
                        unselectedTextColor = TextMuted
                    ),
                    modifier = Modifier.testTag("nav_tab_guide")
                )
            }
        },
        containerColor = TikTokDark
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentTab) {
                0 -> StudioTab(
                    selectedMedia = selectedMedia,
                    config = config,
                    isIndonesian = isIndonesian,
                    onPickMedia = { openPicker() },
                    onRemoveMedia = { viewModel.removeSelectedFile() },
                    onOpenSamples = { viewModel.setShowSampleDialog(true) },
                    onToggleVideo = { viewModel.toggleVideoEnhance(it) },
                    onToggleImage = { viewModel.toggleImageEnhance(it) },
                    onToggle4K = { viewModel.toggle4KUpscale(it) },
                    onApplyPreset = { viewModel.applyPreset(it) },
                    onToggleOverrideOriginal = { viewModel.toggleOverrideOriginal(it) },
                    onUpdateBitrate = { viewModel.updateBitrate(it) },
                    onToggleAudioBoost = { viewModel.toggleAudioBoost(it) },
                    onToggleColorFix = { viewModel.toggleColorFix(it) },
                    onToggleStabilization = { viewModel.toggleStabilization(it) },
                    onStartProcessing = { viewModel.startProcessing() }
                )
                1 -> HistoryTab(
                    historyList = historyList,
                    isIndonesian = isIndonesian,
                    onDeleteItem = { viewModel.deleteHistoryItem(it) },
                    onClearAll = { viewModel.clearAllHistory() },
                    onShareItem = { viewModel.shareToTikTok(context) },
                    onGoToStudio = { viewModel.setTab(0) }
                )
                2 -> GuideTab(
                    isIndonesian = isIndonesian
                )
            }
        }

        // Processing Modal Dialog
        if (showProcessingModal) {
            ProcessingModalDialog(
                state = processingState,
                isIndonesian = isIndonesian,
                onClose = { viewModel.closeProcessingModal() },
                onShareTikTok = { viewModel.shareToTikTok(context) },
                onSaveGallery = { viewModel.saveToGallery(context) }
            )
        }

        // Demo Samples Dialog
        if (showSampleDialog) {
            SampleMediaDialog(
                isIndonesian = isIndonesian,
                onSelectSample = { viewModel.onSampleSelected(it) },
                onDismiss = { viewModel.setShowSampleDialog(false) }
            )
        }

        // Info Dialog
        if (showInfoDialog) {
            InfoGuideDialog(
                isIndonesian = isIndonesian,
                onDismiss = { viewModel.setShowInfoDialog(false) }
            )
        }
    }
}
