package com.example.calculator

import java.math.BigDecimal
import java.math.MathContext

/**
 * Simple calculator engine handling chained operations,
 * percentages, sign toggling, and decimal input.
 */
class CalculatorEngine {

    var display: String = "0"
        private set

    private var storedValue: BigDecimal? = null
    private var pendingOp: Op? = null
    private var newInputExpected: Boolean = true
    private var expression: String = ""

    enum class Op(val symbol: String) { ADD("+"), SUBTRACT("−"), MULTIPLY("×"), DIVIDE("÷") }

    fun onDigit(d: String) {
        if (newInputExpected) {
            display = if (d == ".") "0." else d
            newInputExpected = false
        } else {
            if (d == "." && display.contains(".")) return
            display = if (display == "0" && d != ".") d else display + d
        }
    }

    fun onClear() {
        display = "0"
        storedValue = null
        pendingOp = null
        newInputExpected = true
        expression = ""
    }

    fun onToggleSign() {
        display = if (display.startsWith("-")) display.substring(1)
        else if (display == "0") display else "-$display"
    }

    fun onPercent() {
        val value = display.toBigDecimalOrNull() ?: return
        display = formatResult(value.divide(BigDecimal(100), MathContext.DECIMAL64))
    }

    fun onOperator(op: Op) {
        val current = display.toBigDecimalOrNull() ?: return
        if (pendingOp != null && !newInputExpected) {
            storedValue = compute(storedValue ?: BigDecimal.ZERO, current, pendingOp!!)
            display = formatResult(storedValue!!)
        } else {
            storedValue = current
        }
        pendingOp = op
        expression = "${formatResult(storedValue!!)} ${op.symbol}"
        newInputExpected = true
    }

    fun onEquals() {
        val current = display.toBigDecimalOrNull() ?: return
        val op = pendingOp
        if (op != null) {
            val result = compute(storedValue ?: BigDecimal.ZERO, current, op)
            expression = "${formatResult(storedValue ?: BigDecimal.ZERO)} ${op.symbol} ${display} ="
            display = formatResult(result)
        }
        storedValue = null
        pendingOp = null
        newInputExpected = true
    }

    fun currentExpression(): String = expression

    private fun compute(a: BigDecimal, b: BigDecimal, op: Op): BigDecimal {
        return try {
            when (op) {
                Op.ADD -> a.add(b)
                Op.SUBTRACT -> a.subtract(b)
                Op.MULTIPLY -> a.multiply(b)
                Op.DIVIDE -> if (b.compareTo(BigDecimal.ZERO) == 0) BigDecimal.ZERO else a.divide(b, MathContext.DECIMAL64)
            }
        } catch (e: ArithmeticException) {
            BigDecimal.ZERO
        }
    }

    private fun formatResult(value: BigDecimal): String {
        val stripped = value.stripTrailingZeros()
        return if (stripped.scale() <= 0) stripped.toBigInteger().toString()
        else stripped.toPlainString()
    }

    private fun String.toBigDecimalOrNull(): BigDecimal? = try {
        BigDecimal(this)
    } catch (e: NumberFormatException) {
        null
    }
}
