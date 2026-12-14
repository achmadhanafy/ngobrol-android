package com.hanstudio.ngobrol.feature.home.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hanstudio.ngobrol.ui.theme.NgobrolTheme


@Composable
fun HomeScreen(
    state: HomeUiState
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = state.title,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(text = state.description)
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "Home Screen"
)
@Composable
private fun HomeScreenPreview() {
    NgobrolTheme {
        HomeScreen(
            state = HomeUiState(
                title = "Welcome to Ngobrol",
                description = "Your Kotlin journey starts here"
            )
        )
    }
}