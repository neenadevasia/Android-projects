package com.learning.composebasics

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class PostViewModel: ViewModel() {

    var text by mutableStateOf("No data yet")
        private set

    fun loadPost(){
        viewModelScope.launch {
            try {
                val post = RetrofitInstance.api.getPost()
                text = post.title
            }
            catch (e: Exception){
                text = "Error: ${e.message}"
            }
        }
    }
}