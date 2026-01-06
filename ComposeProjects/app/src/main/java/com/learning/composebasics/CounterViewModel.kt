package com.learning.composebasics

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel

data class CounterUiState(
    val count: Int = 0
)

class CounterViewModel : ViewModel(){
    var uiState by mutableStateOf(CounterUiState())
        private set

    fun onIncrementClicked(){
        uiState = uiState.copy(count = uiState.count + 1)
    }
}