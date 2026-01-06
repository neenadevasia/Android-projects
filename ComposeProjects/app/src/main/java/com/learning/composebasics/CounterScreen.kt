package com.learning.composebasics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CounterScreen(
    modifier: Modifier = Modifier,
    counterViewModel: CounterViewModel = viewModel(),
   // postViewModel: PostViewModel = viewModel()
) {
    val state = counterViewModel.uiState
   // val text = postViewModel.text

    Column(modifier = modifier.fillMaxSize()
        .padding(16.dp), verticalArrangement = Arrangement.Center) {
        Text(
            text = "Count : ${state.count}",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(16.dp))

        Button(onClick = {counterViewModel.onIncrementClicked()}) {
            Text("Increment")
        }

        Spacer(Modifier.height(16.dp))

//        Text(
//            text = text,
//            style = MaterialTheme.typography.titleLarge
//        )
//
//        Spacer(Modifier.height(16.dp))
//
//        Button(onClick = {postViewModel.loadPost()}) {
//            Text("Load Post")
//        }
//

    }
}