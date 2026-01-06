package com.learning.composebasics.grocerylist

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroceryListView( viewModel: GroceryListViewModel = viewModel()) {

    val state by viewModel.uiState.collectAsStateWithLifecycle()
    Scaffold(topBar = { CenterAlignedTopAppBar({Text("Item List", style = MaterialTheme.typography.titleLarge)}) }) { innerPadding ->

        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {

            Row() {
                OutlinedTextField(
                    value = state.name,
                    onValueChange = { viewModel.onItemNameChange(it) },
                    label = { Text("Item Name: ") })
                Spacer(Modifier.width(6.dp))
                Button(onClick = { viewModel.addItem() }) {
                    Text("Add")
                }
            }

            Spacer(Modifier.height(8.dp))

            LazyColumn(modifier = Modifier.weight(1F)) {
                items(items = state.items){ item ->
                    Text(item.name)
                    Spacer(Modifier.height(6.dp))
                }
            }




        }
    }

}