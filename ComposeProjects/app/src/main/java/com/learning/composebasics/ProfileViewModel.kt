package com.learning.composebasics

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class ProfileUiState(
    val isOnline: Boolean = false
)
class ProfileViewModel: ViewModel() {

    var uiState by mutableStateOf(ProfileUiState())
        private set

    fun toggleStatus(){
        uiState = uiState.copy(isOnline = !uiState.isOnline)
    }
}