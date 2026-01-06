package com.learning.composebasics.grocerylist

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update


data class GroceryUiState(
        val name: String = "",
        val items: List<GroceryItem> = emptyList()
        )

class GroceryListViewModel: ViewModel() {

    //var uiState by mutableStateOf(GroceryUiState())
     //   private set
    private val _uiState = MutableStateFlow(GroceryUiState())
    val uiState:  StateFlow<GroceryUiState> = _uiState

    fun onItemNameChange(itemName: String){
       // uiState = uiState.copy(name = itemName.trim())
        _uiState.update { it.copy(name = itemName.trim()) }
    }
    fun addItem(){
        _uiState.update { state ->
            val newItem = GroceryItem(state.items.size, name = state.name)
            state.copy(items = (state.items + newItem).sortedBy { it.name })
        }
        //val newItem = GroceryItem(_uiState.items.size, name = _uiState.name)
        //val updated = (uiState.items + new.sortedBy { it.name }
        //uiState = uiState.copy(items = uiState.items + newItem)
        //uiState = uiState.copy(items = (uiState.items + newItem).sortedBy { it.name })
    }
}