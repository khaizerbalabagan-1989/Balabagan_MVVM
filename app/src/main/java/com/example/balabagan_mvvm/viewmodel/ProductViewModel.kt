package com.example.balabagan_mvvm.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.balabagan_mvvm.model.Product

class ProductViewModel : ViewModel() {

    private val _products = MutableStateFlow(
        listOf(
            Product(1, "The Manuscript", "Soft-bound poetry notebook", "₱499"),
            Product(2, "Midnight Ink", "Black gel pen with matte finish", "₱199"),
            Product(3, "Silent Typewriter", "Vintage-style keyboard cover", "₱899"),
            Product(4, "Paper Rings", "Minimalist silver bookmark", "₱299")
        )
    )

    val products: StateFlow<List<Product>> = _products
}
