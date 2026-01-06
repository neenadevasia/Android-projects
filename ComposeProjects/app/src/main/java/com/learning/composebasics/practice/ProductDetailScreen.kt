package com.learning.composebasics.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProductDetailScreen (modifier: Modifier = Modifier, productId: Int,
                         viewModel: ProductViewModel){
    val state = viewModel.uiState
    val product = state.allProducts.firstOrNull{it.id == productId}

    if(product == null){
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
            Text("Product not Found!")
        }
    }
    else{
        Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(product.title, style = MaterialTheme.typography.headlineSmall )
            Text(product.category, style = MaterialTheme.typography.titleLarge)
            Text("$${product.price}", style = MaterialTheme.typography.titleMedium)
            Text(product.description, style = MaterialTheme.typography.bodyMedium)
        }
    }
}