package com.hanstudio.ngobrol.core.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hanstudio.ngobrol.ui.theme.NgobrolTheme

/**
 * Reusable OTP code input rendered as a row of rounded digit boxes.
 *
 * Uses a single underlying [BasicTextField] so keyboard entry, backspace, and paste
 * work seamlessly across all boxes.
 */
@Composable
fun OtpCodeInput(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    length: Int = 6,
    enabled: Boolean = true,
    isError: Boolean = false,
    boxSpacing: Dp = 8.dp,
    onOtpComplete: ((String) -> Unit)? = null,
) {
    require(length > 0) { "OTP length must be greater than 0." }

    val sanitizedValue = remember(value, length) {
        value.filter(Char::isDigit).take(length)
    }

    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()

    BasicTextField(
        value = TextFieldValue(
            text = sanitizedValue,
            selection = TextRange(sanitizedValue.length),
        ),
        onValueChange = { newValue ->
            val filtered = newValue.text.filter(Char::isDigit).take(length)
            if (filtered != sanitizedValue) {
                onValueChange(filtered)
                if (filtered.length == length) {
                    onOtpComplete?.invoke(filtered)
                }
            }
        },
        modifier = modifier.semantics {
            contentDescription = "OTP code input, ${sanitizedValue.length} of $length digits entered"
        },
        enabled = enabled,
        singleLine = true,
        interactionSource = interactionSource,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.NumberPassword,
            imeAction = ImeAction.Done,
        ),
        keyboardActions = KeyboardActions(
            onDone = {
                if (sanitizedValue.length == length) {
                    onOtpComplete?.invoke(sanitizedValue)
                }
            }
        ),
        textStyle = TextStyle(color = Color.Transparent),
        cursorBrush = SolidColor(Color.Transparent),
        decorationBox = { innerTextField ->
            Box(contentAlignment = Alignment.Center) {
                // Keep innerTextField composed so focus, IME, and paste remain attached.
                Box(modifier = Modifier.size(0.dp)) {
                    innerTextField()
                }
                OtpCodeCells(
                    value = sanitizedValue,
                    length = length,
                    isFocused = isFocused,
                    enabled = enabled,
                    isError = isError,
                    boxSpacing = boxSpacing
                )
            }
        }
    )
}

@Composable
private fun OtpCodeCells(
    value: String,
    length: Int,
    isFocused: Boolean,
    enabled: Boolean,
    isError: Boolean,
    boxSpacing: Dp,
) {
    val activeIndex = value.length.coerceAtMost(length - 1)

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(boxSpacing, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(length) { index ->
            val char = value.getOrNull(index)?.toString().orEmpty()
            val isCurrent = (isFocused && enabled) && (index == activeIndex)

            OtpDigitBox(
                digit = char,
                isFocused = isCurrent,
                isError = isError,
                enabled = enabled,
                modifier = Modifier
                    .weight(1f, fill = false)
                    .width(50.dp)
                    .height(54.dp)
            )
        }
    }
}

@Composable
private fun OtpDigitBox(
    digit: String,
    isFocused: Boolean,
    isError: Boolean,
    enabled: Boolean,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(14.dp)
    val defaultBorderColor = Color(0xFF898782)

    val borderColor = when {
        !enabled -> defaultBorderColor.copy(alpha = 0.4f)
        isError -> MaterialTheme.colorScheme.error
        isFocused -> MaterialTheme.colorScheme.primary
        else -> defaultBorderColor
    }
    val borderWidth = if (isFocused || isError) 2.dp else 1.5.dp
    val backgroundColor = if (enabled) Color.White else Color.White.copy(alpha = 0.7f)
    val textColor = if (enabled) Color(0xFF1A2026) else Color(0xFF1A2026).copy(alpha = 0.5f)

    Box(
        modifier = modifier
            .clip(shape)
            .background(color = backgroundColor, shape = shape)
            .border(width = borderWidth, color = borderColor, shape = shape),
        contentAlignment = Alignment.Center
    ) {
        if (digit.isNotEmpty()) {
            Text(
                text = digit,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )
            )
        }
    }
}

@Preview(showBackground = true, name = "OTP Input - Partial Active")
@Composable
private fun OtpCodeInputPartialPreview() {
    NgobrolTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            Box(modifier = Modifier.padding(20.dp)) {
                OtpCodeCells(
                    value = "482",
                    length = 6,
                    isFocused = true,
                    enabled = true,
                    isError = false,
                    boxSpacing = 8.dp
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "OTP Input - Interactive 6 Digits")
@Composable
private fun OtpCodeInputInteractivePreview() {
    NgobrolTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            var otp by remember { mutableStateOf("482") }
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OtpCodeInput(
                    value = otp,
                    onValueChange = { otp = it },
                    length = 6
                )
                OtpCodeInput(
                    value = "1234",
                    onValueChange = {},
                    length = 4
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "OTP Input - Error State")
@Composable
private fun OtpCodeInputErrorPreview() {
    NgobrolTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            Box(modifier = Modifier.padding(20.dp)) {
                OtpCodeInput(
                    value = "482910",
                    onValueChange = {},
                    length = 6,
                    isError = true
                )
            }
        }
    }
}
