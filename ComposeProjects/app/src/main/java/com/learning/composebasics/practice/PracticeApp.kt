package com.learning.composebasics.practice

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun PracticeApp () {

    val navController = rememberNavController()
    val pViewModel: ProductViewModel = viewModel()

    NavHost(navController, startDestination = "search") {
        composable("search") {ProductSearchScreen(viewModel = pViewModel, onProductClick =
                    { id -> navController.navigate("details/$id") }) }

        composable("details/{productId}") {
           backStackEntry ->
             val id = backStackEntry.arguments?.getString("productId")
                 ?.toIntOrNull() ?: return@composable

            ProductDetailScreen(viewModel = pViewModel, productId = id)
        }
    }
}
