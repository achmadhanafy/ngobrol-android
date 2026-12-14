package com.hanstudio.ngobrol

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.activity.enableEdgeToEdge
import com.hanstudio.ngobrol.feature.home.presentation.HomeRoute
import com.hanstudio.ngobrol.feature.home.presentation.HomeScreen
import com.hanstudio.ngobrol.feature.home.presentation.HomeViewModel
import com.hanstudio.ngobrol.ui.theme.NgobrolTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NgobrolTheme {
                HomeRoute()
            }
        }
    }
}