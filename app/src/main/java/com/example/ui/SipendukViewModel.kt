package com.example.ui

import androidx.lifecycle.ViewModel
import java.io.File
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class PendingExportFile(
    val fileName: String,
    val mimeType: String,
    val cachedFile: File,
)

data class SipendukUiState(
    val isLoading: Boolean = true,
    val loadProgress: Int = 0,
    val hasMainFrameError: Boolean = false,
    val errorDescription: String? = null,
    val pendingExport: PendingExportFile? = null,
)

class SipendukViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(SipendukUiState())
    val uiState: StateFlow<SipendukUiState> = _uiState.asStateFlow()

    fun onPageStarted() {
        _uiState.update {
            it.copy(
                isLoading = true,
                hasMainFrameError = false,
                errorDescription = null,
            )
        }
    }

    fun onProgressChanged(progress: Int) {
        _uiState.update {
            it.copy(
                loadProgress = progress,
                isLoading = progress in 0..99,
            )
        }
    }

    fun onPageFinished() {
        _uiState.update {
            it.copy(
                isLoading = false,
                loadProgress = 100,
            )
        }
    }

    fun onMainFrameError(description: String?) {
        _uiState.update {
            it.copy(
                isLoading = false,
                hasMainFrameError = true,
                errorDescription = description,
            )
        }
    }

    fun onFileExportReady(exportFile: PendingExportFile) {
        _uiState.update { it.copy(pendingExport = exportFile) }
    }

    fun dismissExportSheet() {
        _uiState.update { it.copy(pendingExport = null) }
    }
}
