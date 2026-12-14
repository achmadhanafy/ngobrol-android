package com.hanstudio.ngobrol.feature.home.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HomeRoute(
    viewModel: HomeViewModel = viewModel ()
) {
    val state by viewModel.uiState
        .collectAsStateWithLifecycle()

    HomeScreen(state = state)
}