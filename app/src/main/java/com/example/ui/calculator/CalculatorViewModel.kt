package com.example.ui.calculator

import androidx.lifecycle.ViewModel
import com.example.domain.math.AngleMode
import com.example.domain.math.EvalResult
import com.example.domain.math.MathEngine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CalculatorViewModel : ViewModel() {
  private val _uiState = MutableStateFlow(CalculatorUiState())
  val uiState: StateFlow<CalculatorUiState> = _uiState.asStateFlow()

  private val binaryOps = setOf('+', '−', '×', '÷', '^')
  private val funcPrefixes =
    listOf("asin(", "acos(", "atan(", "sqrt(", "root(", "sin(", "cos(", "tan(", "log(", "abs(", "ln(")

  fun onToggleScientificMode() {
    _uiState.update { it.copy(isScientificExpanded = !it.isScientificExpanded) }
  }

  fun onToggleAngleMode() {
    _uiState.update { state ->
      val nextMode = if (state.angleMode == AngleMode.DEG) AngleMode.RAD else AngleMode.DEG
      if (state.expression.isBlank()) {
        state.copy(angleMode = nextMode)
      } else {
        updateWithPreview(
          expr = state.expression,
          isJustEvaluated = state.isJustEvaluated,
          angleMode = nextMode,
          isScientificExpanded = state.isScientificExpanded,
        )
      }
    }
  }

  fun onDigit(digit: String) {
    if (digit.length != 1 || !digit[0].isDigit()) return
    _uiState.update { state ->
      val baseExpr = if (state.isJustEvaluated) "" else state.expression
      val nextExpr =
        if (baseExpr == "0") {
          digit
        } else if (baseExpr.endsWith("0") && isStandaloneZeroAtEnd(baseExpr)) {
          baseExpr.dropLast(1) + digit
        } else {
          baseExpr + digit
        }
      updateWithPreview(nextExpr, isJustEvaluated = false, state.angleMode, state.isScientificExpanded)
    }
  }

  fun onDecimal() {
    _uiState.update { state ->
      val baseExpr = if (state.isJustEvaluated) "" else state.expression
      val currentNumber = extractTrailingNumberToken(baseExpr)
      if (currentNumber.contains('.')) {
        return@update state
      }
      val nextExpr =
        when {
          baseExpr.isEmpty() -> "0."
          baseExpr.last() in binaryOps || baseExpr.last() == '(' || baseExpr.last() == ',' ->
            baseExpr + "0."
          baseExpr.last() == ')' || baseExpr.last() == '%' || baseExpr.last() == '!' ||
            baseExpr.last() == 'π' || baseExpr.last() == 'e' -> baseExpr + "×0."
          else -> baseExpr + "."
        }
      updateWithPreview(nextExpr, isJustEvaluated = false, state.angleMode, state.isScientificExpanded)
    }
  }

  fun onOperator(op: String) {
    if (op.length != 1 || op[0] !in binaryOps) return
    val opChar = op[0]
    _uiState.update { state ->
      val baseExpr =
        if (state.isJustEvaluated && state.errorMessage == null) {
          state.resultDisplay
        } else {
          state.expression
        }

      if (baseExpr.isEmpty()) {
        return@update if (opChar == '−') {
          updateWithPreview("−", isJustEvaluated = false, state.angleMode, state.isScientificExpanded)
        } else {
          state
        }
      }

      val last = baseExpr.last()
      val nextExpr =
        when {
          last == '(' || last == ',' -> if (opChar == '−') baseExpr + "−" else baseExpr
          last in binaryOps -> {
            if (baseExpr.length == 1 || baseExpr[baseExpr.length - 2] == '(' ||
              baseExpr[baseExpr.length - 2] == ',' || baseExpr[baseExpr.length - 2] == '^'
            ) {
              baseExpr
            } else if (opChar == '−' && last == '^') {
              baseExpr + "−"
            } else {
              baseExpr.dropLast(1) + opChar
            }
          }
          last == '.' -> baseExpr.dropLast(1) + opChar
          else -> baseExpr + opChar
        }
      updateWithPreview(nextExpr, isJustEvaluated = false, state.angleMode, state.isScientificExpanded)
    }
  }

  fun onFunction(name: String) {
    _uiState.update { state ->
      val baseExpr = if (state.isJustEvaluated) "" else state.expression
      val nextExpr =
        if (baseExpr.isNotEmpty() && baseExpr.last() == '.') {
          baseExpr.dropLast(1) + "$name("
        } else {
          baseExpr + "$name("
        }
      updateWithPreview(nextExpr, isJustEvaluated = false, state.angleMode, state.isScientificExpanded)
    }
  }

  fun onConstant(symbol: String) {
    if (symbol != "π" && symbol != "e") return
    _uiState.update { state ->
      val baseExpr = if (state.isJustEvaluated) "" else state.expression
      val nextExpr =
        if (baseExpr.isNotEmpty() && baseExpr.last() == '.') {
          baseExpr.dropLast(1) + symbol
        } else {
          baseExpr + symbol
        }
      updateWithPreview(nextExpr, isJustEvaluated = false, state.angleMode, state.isScientificExpanded)
    }
  }

  fun onPowerSquare() {
    _uiState.update { state ->
      val baseExpr =
        if (state.isJustEvaluated && state.errorMessage == null) {
          state.resultDisplay
        } else {
          state.expression
        }
      val last = baseExpr.lastOrNull() ?: return@update state
      if (last.isDigit() || last == ')' || last == 'π' || last == 'e') {
        updateWithPreview(
          baseExpr + "^2",
          isJustEvaluated = false,
          state.angleMode,
          state.isScientificExpanded,
        )
      } else {
        state
      }
    }
  }

  fun onPowerY() {
    onOperator("^")
  }

  fun onReciprocal() {
    _uiState.update { state ->
      val baseExpr = if (state.isJustEvaluated) "" else state.expression
      val nextExpr = baseExpr + "1÷("
      updateWithPreview(nextExpr, isJustEvaluated = false, state.angleMode, state.isScientificExpanded)
    }
  }

  fun onFactorial() {
    _uiState.update { state ->
      val baseExpr =
        if (state.isJustEvaluated && state.errorMessage == null) {
          state.resultDisplay
        } else {
          state.expression
        }
      val last = baseExpr.lastOrNull() ?: return@update state
      if (last.isDigit() || last == ')') {
        updateWithPreview(
          baseExpr + "!",
          isJustEvaluated = false,
          state.angleMode,
          state.isScientificExpanded,
        )
      } else {
        state
      }
    }
  }

  fun onSciNotation() {
    _uiState.update { state ->
      val baseExpr =
        if (state.isJustEvaluated && state.errorMessage == null) {
          state.resultDisplay
        } else {
          state.expression
        }
      val last = baseExpr.lastOrNull() ?: return@update state
      if (last.isDigit()) {
        updateWithPreview(
          baseExpr + "E",
          isJustEvaluated = false,
          state.angleMode,
          state.isScientificExpanded,
        )
      } else {
        state
      }
    }
  }

  fun onComma() {
    _uiState.update { state ->
      val expr = state.expression
      val last = expr.lastOrNull() ?: return@update state
      if (expr.count { it == '(' } > expr.count { it == ')' } &&
        (last.isDigit() || last == ')' || last == 'π' || last == 'e' || last == '!')
      ) {
        updateWithPreview(
          expr + ",",
          isJustEvaluated = false,
          state.angleMode,
          state.isScientificExpanded,
        )
      } else {
        state
      }
    }
  }

  fun onParenthesis(paren: String) {
    if (paren != "(" && paren != ")") return
    _uiState.update { state ->
      val baseExpr = if (state.isJustEvaluated) "" else state.expression
      if (paren == "(") {
        val nextExpr =
          if (baseExpr.isNotEmpty() && baseExpr.last() == '.') {
            baseExpr.dropLast(1) + "("
          } else {
            baseExpr + "("
          }
        updateWithPreview(nextExpr, isJustEvaluated = false, state.angleMode, state.isScientificExpanded)
      } else {
        val openCount = baseExpr.count { it == '(' }
        val closeCount = baseExpr.count { it == ')' }
        val last = baseExpr.lastOrNull()
        if (openCount > closeCount && last != null && last != '(' && last != ',' && last !in binaryOps) {
          updateWithPreview(
            baseExpr + ")",
            isJustEvaluated = false,
            state.angleMode,
            state.isScientificExpanded,
          )
        } else {
          state
        }
      }
    }
  }

  fun onPercent() {
    _uiState.update { state ->
      val baseExpr =
        if (state.isJustEvaluated && state.errorMessage == null) {
          state.resultDisplay
        } else {
          state.expression
        }
      val last = baseExpr.lastOrNull() ?: return@update state
      if (last.isDigit() || last == ')') {
        updateWithPreview(
          baseExpr + "%",
          isJustEvaluated = false,
          state.angleMode,
          state.isScientificExpanded,
        )
      } else {
        state
      }
    }
  }

  fun onToggleSign() {
    _uiState.update { state ->
      val baseExpr =
        if (state.isJustEvaluated && state.errorMessage == null) {
          state.resultDisplay
        } else {
          state.expression
        }
      if (baseExpr.isEmpty()) {
        return@update updateWithPreview(
          "−",
          isJustEvaluated = false,
          state.angleMode,
          state.isScientificExpanded,
        )
      }
      if (baseExpr == "−") {
        return@update updateWithPreview(
          "",
          isJustEvaluated = false,
          state.angleMode,
          state.isScientificExpanded,
        )
      }

      val wrappedRegex = Regex("""\(−(\d+(?:\.\d+)?)\)$""")
      val wrappedMatch = wrappedRegex.find(baseExpr)
      if (wrappedMatch != null) {
        val num = wrappedMatch.groupValues[1]
        val nextExpr = baseExpr.removeRange(wrappedMatch.range) + num
        return@update updateWithPreview(
          nextExpr,
          isJustEvaluated = false,
          state.angleMode,
          state.isScientificExpanded,
        )
      }

      if (baseExpr.startsWith("−") && baseExpr.drop(1).all { it.isDigit() || it == '.' }) {
        return@update updateWithPreview(
          baseExpr.drop(1),
          isJustEvaluated = false,
          state.angleMode,
          state.isScientificExpanded,
        )
      }

      val trailingNum = extractTrailingNumberToken(baseExpr)
      if (trailingNum.isNotEmpty()) {
        val prefix = baseExpr.dropLast(trailingNum.length)
        val nextExpr =
          if (prefix.isEmpty()) {
            "−$trailingNum"
          } else {
            "$prefix(−$trailingNum)"
          }
        return@update updateWithPreview(
          nextExpr,
          isJustEvaluated = false,
          state.angleMode,
          state.isScientificExpanded,
        )
      }

      state
    }
  }

  fun onBackspace() {
    _uiState.update { state ->
      if (state.expression.isEmpty()) {
        return@update state.copy(
          resultDisplay = "0",
          previewResult = "",
          errorMessage = null,
          isJustEvaluated = false,
        )
      }
      val matchedFunc = funcPrefixes.firstOrNull { state.expression.endsWith(it) }
      val nextExpr =
        if (matchedFunc != null) {
          state.expression.dropLast(matchedFunc.length)
        } else {
          state.expression.dropLast(1)
        }
      updateWithPreview(nextExpr, isJustEvaluated = false, state.angleMode, state.isScientificExpanded)
    }
  }

  fun onClear() {
    _uiState.update { state ->
      CalculatorUiState(
        isScientificExpanded = state.isScientificExpanded,
        angleMode = state.angleMode,
      )
    }
  }

  fun onEquals() {
    _uiState.update { state ->
      val expr = state.expression
      if (expr.isBlank()) return@update state
      when (val res = MathEngine.evaluate(expr, angleMode = state.angleMode)) {
        is EvalResult.Success ->
          state.copy(
            resultDisplay = res.formatted,
            previewResult = "",
            errorMessage = null,
            isJustEvaluated = true,
          )
        is EvalResult.Error ->
          state.copy(
            errorMessage = res.message,
            isJustEvaluated = false,
          )
      }
    }
  }

  fun getCopyableResult(): String {
    val state = _uiState.value
    return when {
      state.errorMessage != null -> state.resultDisplay
      state.isJustEvaluated -> state.resultDisplay
      state.previewResult.isNotBlank() -> state.previewResult
      state.expression.isNotBlank() -> state.expression
      else -> state.resultDisplay
    }
  }

  private fun updateWithPreview(
    expr: String,
    isJustEvaluated: Boolean,
    angleMode: AngleMode,
    isScientificExpanded: Boolean,
  ): CalculatorUiState {
    if (expr.isBlank()) {
      return CalculatorUiState(
        isScientificExpanded = isScientificExpanded,
        angleMode = angleMode,
      )
    }
    val preview =
      when (val res = MathEngine.evaluate(expr, angleMode = angleMode)) {
        is EvalResult.Success -> res.formatted
        is EvalResult.Error -> ""
      }
    return CalculatorUiState(
      expression = expr,
      resultDisplay = if (preview.isNotEmpty()) preview else _uiState.value.resultDisplay,
      previewResult = preview,
      errorMessage = null,
      isJustEvaluated = isJustEvaluated,
      isScientificExpanded = isScientificExpanded,
      angleMode = angleMode,
    )
  }

  private fun extractTrailingNumberToken(expr: String): String {
    var i = expr.length - 1
    while (i >= 0 && (expr[i].isDigit() || expr[i] == '.')) {
      i--
    }
    return expr.substring(i + 1)
  }

  private fun isStandaloneZeroAtEnd(expr: String): Boolean {
    if (!expr.endsWith("0")) return false
    if (expr.length == 1) return true
    val prev = expr[expr.length - 2]
    return prev in binaryOps || prev == '(' || prev == ','
  }
}
