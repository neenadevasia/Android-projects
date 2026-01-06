package com.learning.composebasics.practice

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductSearchScreen(modifier: Modifier = Modifier,
                        viewModel: ProductViewModel, onProductClick: (Int) -> Unit) {

    val state = viewModel.uiState

    LaunchedEffect(Unit) {
        viewModel.loadProducts()
    }
    Scaffold(topBar = {
        CenterAlignedTopAppBar(title = {Text("Products")})
    }) { innerPadding ->

        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)
            .padding(16.dp)) {
            OutlinedTextField(
                value = state.query,
                onValueChange = { viewModel.onQueryChange(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Search Products") },
                keyboardOptions = KeyboardOptions.Default.copy(
                    imeAction = ImeAction.Search
                ),
                keyboardActions = KeyboardActions(
                    onSearch = { viewModel.onQueryChange(state.query) }
                )
            )


            Spacer(Modifier.height(12.dp))

            if (state.errorMessage != null) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Error:${state.errorMessage}")
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(state.filteredProducts) { product -> ProductCard(modifier, product, onClick = {id -> onProductClick(id)})
//                        Column(Modifier.padding(vertical = 8.dp)) {
//                            Text(product.title, style = MaterialTheme.typography.titleMedium)
//                            Text("\$${product.price}", style = MaterialTheme.typography.bodyMedium)
//                            VerticalDivider()
//                        }
                        Spacer(Modifier.height(6.dp))
                    }
                }
            }
        }
    }

}

@Composable
fun ProductCard(modifier: Modifier = Modifier,product: Product, onClick: (Int) -> Unit ){
    Card(modifier = modifier.fillMaxWidth().clickable{onClick(product.id)},
        elevation = CardDefaults.cardElevation(2.dp)) {

        Column(Modifier.padding(8.dp)) {
            Text(product.title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text("\$${product.price}", style = MaterialTheme.typography.bodyMedium)
            //Spacer(Modifier.height(6.dp))
        }
    }
}