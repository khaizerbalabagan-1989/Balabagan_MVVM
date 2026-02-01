package com.example.balabagan_mvvm.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import com.example.balabagan_mvvm.viewmodel.ProductViewModel
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun ProductScreen(productViewModel: ProductViewModel = viewModel()) {

    val products by productViewModel.products.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = "Quiet Things",
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "Objects inspired by sleepless thoughts",
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {
                items(products) { product ->
                    ProductCard(product)
                }
            }
        }
    }
}

@Composable
fun ProductCard(product: com.example.balabagan_mvvm.model.Product) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(text = product.name, style = MaterialTheme.typography.titleMedium)

            Text(
                text = product.description,
                style = MaterialTheme.typography.bodySmall,
                fontStyle = FontStyle.Italic
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = product.price,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
