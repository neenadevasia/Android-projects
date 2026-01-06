package com.learning.composebasics.practice

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

data class ProductSearchUiState(
    val query: String = "hey",
    val allProducts: List<Product> = emptyList(),
    val filteredProducts: List<Product> = emptyList(),
    val errorMessage: String? = null

)

class ProductViewModel: ViewModel() {
    var uiState by mutableStateOf( ProductSearchUiState())
        private set

    fun loadProducts(){
        viewModelScope.launch {
            try {
                val products = RetrofitInstance().api.getProducts()
                uiState = uiState.copy(allProducts = products,
                            filteredProducts = products,
                            errorMessage = null)
            }
            catch(e: Exception){
                uiState = uiState.copy(errorMessage = e.message)
            }
        }
    }

    fun onQueryChange(text: String) {
        val filtered = if(text.isBlank()) {
                        uiState.allProducts
                        }
                        else {
                            uiState.allProducts.filter{product ->
                                product.title.contains(text,ignoreCase = true) ||
                                product.description.contains(text, ignoreCase = true)||
                                product.category.contains(text,ignoreCase = true)
                            }
                        }
        uiState = uiState.copy(query = text, filteredProducts = filtered)
    }

}