package com.pixelpulse.app

data class Product(
    val id: String,
    val name: String,
    val label: String,
    val category: String,
    val description: String,
    val price: String,
    val images: List<Int>
)
