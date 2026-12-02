package com.example

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class CelebrationUiState(
    val isCongratulated: Boolean = false,
    val celebrationCount: Int = 0,
    val burstId: Int = 0,
    val messageIndex: Int = 0,
)

class CelebrationViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CelebrationUiState())
    val uiState: StateFlow<CelebrationUiState> = _uiState.asStateFlow()

    fun onCelebrateClick() {
        _uiState.update { current ->
            val nextCount = current.celebrationCount + 1
            current.copy(
                isCongratulated = true,
                celebrationCount = nextCount,
                burstId = current.burstId + 1,
                messageIndex = (nextCount - 1) % MESSAGE_VARIANTS,
            )
        }
    }

    fun onResetClick() {
        _uiState.update { current ->
            current.copy(
                isCongratulated = false,
                burstId = 0,
            )
        }
    }

    private companion object {
        const val MESSAGE_VARIANTS = 4
    }
}
