package com.example.balabagan_mvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.balabagan_mvvm.ui.theme.Balabagan_MvvmTheme
import com.example.balabagan_mvvm.view.ProductScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Balabagan_MvvmTheme {
                ProductScreen()
            }
        }
    }
}
