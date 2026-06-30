package com.example.calculator.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val BackgroundDark = Color(0xFF0E0E10)
val ScreenText = Color(0xFFFFFFFF)
val ExpressionText = Color(0xFF8A8A8E)
val OperatorOrange = Color(0xFFFF9F0A)
val FunctionGray = Color(0xFFA5A5AA)
val FunctionGrayBg = Color(0xFFD4D4D2)
val DigitGray = Color(0xFF2C2C2E)
val OnOperatorOrangePressed = Color(0xFFFFC368)

private val CalculatorColorScheme = darkColorScheme(
    background = BackgroundDark,
    surface = DigitGray,
    primary = OperatorOrange,
    onBackground = ScreenText,
    onSurface = ScreenText
)

@Composable
fun CalculatorTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CalculatorColorScheme,
        typography = MaterialTheme.typography,
        content = content
    )
}
