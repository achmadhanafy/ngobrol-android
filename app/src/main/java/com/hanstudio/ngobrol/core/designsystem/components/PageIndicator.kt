package com.hanstudio.ngobrol.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun PageIndicator(
    pageCount: Int,
    currentPage: Int,
    modifier: Modifier = Modifier
) {
    Row (
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(pageCount) { index ->

            val selected = index == currentPage

            Box(
                modifier = Modifier
                    .height(6.dp)
                    .width(
                        if (selected) 20.dp else 6.dp
                    )
                    .clip(CircleShape)
                    .background(
                        if (selected) {
                            Color(0xFF11796F)
                        } else {
                            Color(0xFFD5D5D5)
                        }
                    )
            )
        }
    }
}