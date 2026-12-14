package com.hanstudio.ngobrol.core.designsystem.components

import androidx.compose.material3.Checkbox
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.hanstudio.ngobrol.ui.theme.NgobrolTheme

@Composable
fun AppCheckbox(
    checked: Boolean,
    onCheckedChange:  ((Boolean) -> Unit)
){
    Checkbox(
      checked = checked,
        onCheckedChange = onCheckedChange,
    )
}

@Preview(showBackground = true, name = "Unchecked")
@Composable
private fun AppCheckboxUncheckedPreview() {
    NgobrolTheme {
        AppCheckbox(
            checked = false,
            onCheckedChange = {}
        )
    }
}

@Preview(showBackground = true, name = "Checked")
@Composable
private fun AppCheckboxCheckedPreview() {
    NgobrolTheme {
        AppCheckbox(
            checked = true,
            onCheckedChange = {}
        )
    }
}
