package com.learning.composebasics.practice

import android.media.Rating

data class Product (
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    val rating: Rating

    )