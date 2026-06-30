package com.example.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculator.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculatorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = BackgroundDark
                ) {
                    CalculatorScreen()
                }
            }
        }
    }
}

private enum class Key { CLEAR, SIGN, PERCENT, DIVIDE, MULTIPLY, SUBTRACT, ADD, EQUALS, DOT }

@Composable
fun CalculatorScreen() {
    val engine = remember { CalculatorEngine() }
    var display by remember { mutableStateOf(engine.display) }
    var expression by remember { mutableStateOf(engine.currentExpression()) }

    fun refresh() {
        display = engine.display
        expression = engine.currentExpression()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        // Display area
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.Bottom
        ) {
            BasicText(
                text = expression,
                style = TextStyle(color = ExpressionText, fontSize = 28.sp, fontWeight = FontWeight.Light)
            )
            Spacer(modifier = Modifier.height(8.dp))
            BasicText(
                text = display,
                style = TextStyle(
                    color = ScreenText,
                    fontSize = if (display.length > 8) 56.sp else 80.sp,
                    fontWeight = FontWeight.Light
                )
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        val rows = listOf(
            listOf("AC", "+/-", "%", "÷"),
            listOf("7", "8", "9", "×"),
            listOf("4", "5", "6", "−"),
            listOf("1", "2", "3", "+"),
            listOf("0", ".", "=")
        )

        rows.forEach { row ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                row.forEach { label ->
                    val isZero = label == "0"
                    CalcButton(
                        label = label,
                        modifier = if (isZero) Modifier.weight(2f) else Modifier.weight(1f),
                        wide = isZero
                    ) {
                        handlePress(label, engine)
                        refresh()
                    }
                }
            }
        }
    }
}

private fun handlePress(label: String, engine: CalculatorEngine) {
    when (label) {
        "AC" -> engine.onClear()
        "+/-" -> engine.onToggleSign()
        "%" -> engine.onPercent()
        "÷" -> engine.onOperator(CalculatorEngine.Op.DIVIDE)
        "×" -> engine.onOperator(CalculatorEngine.Op.MULTIPLY)
        "−" -> engine.onOperator(CalculatorEngine.Op.SUBTRACT)
        "+" -> engine.onOperator(CalculatorEngine.Op.ADD)
        "=" -> engine.onEquals()
        "." -> engine.onDigit(".")
        else -> engine.onDigit(label)
    }
}

@Composable
private fun CalcButton(
    label: String,
    modifier: Modifier = Modifier,
    wide: Boolean = false,
    onClick: () -> Unit
) {
    val isOperator = label in listOf("÷", "×", "−", "+", "=")
    val isFunction = label in listOf("AC", "+/-", "%")

    val backgroundColor = when {
        isOperator -> OperatorOrange
        isFunction -> FunctionGrayBg
        else -> DigitGray
    }
    val textColor = when {
        isOperator -> Color.White
        isFunction -> Color.Black
        else -> Color.White
    }

    Button(
        onClick = onClick,
        modifier = modifier
            .height(72.dp),
        shape = if (wide) RoundedCornerShape(36.dp) else CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = textColor
        ),
        contentPadding = PaddingValues(0.dp)
    ) {
        BasicText(
            text = label,
            style = TextStyle(fontSize = 30.sp, color = textColor, fontWeight = FontWeight.Normal)
        )
    }
}
