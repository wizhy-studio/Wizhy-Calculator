package com.example.domain.math

import java.math.BigDecimal
import java.math.MathContext

/**
 * Pure-Kotlin deterministic mathematical expression parser and evaluator.
 * Uses recursive descent with BigDecimal (DECIMAL128) precision — never eval/JS.
 */
object MathEngine {
  private val MC = MathContext.DECIMAL128
  private val HUNDRED = BigDecimal(100)

  private sealed interface Token {
    data class Number(val text: String) : Token

    data class Op(val symbol: Char) : Token

    data object LParen : Token

    data object RParen : Token

    data object Percent : Token
  }

  private sealed interface Expr {
    data class Literal(val value: BigDecimal) : Expr

    data class UnaryMinus(val inner: Expr) : Expr

    data class Percent(val inner: Expr) : Expr

    data class Binary(val op: Char, val left: Expr, val right: Expr) : Expr
  }

  private class ParseException(message: String) : RuntimeException(message)

  private class EvalException(message: String) : RuntimeException(message)

  fun evaluate(
    rawExpression: String,
    precision: Int? = null,
    useGrouping: Boolean = false,
  ): EvalResult {
    val trimmed = rawExpression.trim()
    if (trimmed.isEmpty()) {
      return EvalResult.Error("Empty expression")
    }

    return try {
      val tokens = tokenize(trimmed)
      val parser = Parser(tokens)
      val ast = parser.parse()
      val value = eval(ast)
      EvalResult.Success(
        value = value,
        formatted = NumberFormatter.format(value, precision = precision, useGrouping = useGrouping),
      )
    } catch (e: ParseException) {
      EvalResult.Error(e.message ?: "Invalid expression")
    } catch (e: EvalException) {
      EvalResult.Error(e.message ?: "Math error")
    } catch (_: ArithmeticException) {
      EvalResult.Error("Result out of range")
    }
  }

  private fun tokenize(input: String): List<Token> {
    val tokens = mutableListOf<Token>()
    var i = 0
    while (i < input.length) {
      val ch = input[i]
      when {
        ch.isWhitespace() -> i++
        ch.isDigit() || ch == '.' -> {
          val start = i
          var dotCount = 0
          while (i < input.length && (input[i].isDigit() || input[i] == '.')) {
            if (input[i] == '.') dotCount++
            if (dotCount > 1) throw ParseException("Invalid number")
            i++
          }
          val numText = input.substring(start, i)
          if (numText == ".") throw ParseException("Invalid number")
          // Implicit multiplication: ) 5 or % 5
          val prev = tokens.lastOrNull()
          if (prev is Token.RParen || prev is Token.Percent) {
            tokens.add(Token.Op('*'))
          }
          tokens.add(Token.Number(numText))
        }
        ch == '+' -> {
          tokens.add(Token.Op('+'))
          i++
        }
        ch == '-' || ch == '−' -> {
          tokens.add(Token.Op('-'))
          i++
        }
        ch == '*' || ch == '×' -> {
          tokens.add(Token.Op('*'))
          i++
        }
        ch == '/' || ch == '÷' -> {
          tokens.add(Token.Op('/'))
          i++
        }
        ch == '%' -> {
          tokens.add(Token.Percent)
          i++
        }
        ch == '(' -> {
          val prev = tokens.lastOrNull()
          if (prev is Token.Number || prev is Token.RParen || prev is Token.Percent) {
            tokens.add(Token.Op('*'))
          }
          tokens.add(Token.LParen)
          i++
        }
        ch == ')' -> {
          tokens.add(Token.RParen)
          i++
        }
        else -> throw ParseException("Invalid character: $ch")
      }
    }
    return tokens
  }

  private class Parser(private val tokens: List<Token>) {
    private var pos = 0

    private fun peek(): Token? = tokens.getOrNull(pos)

    private fun consume(): Token = tokens[pos++]

    fun parse(): Expr {
      if (tokens.isEmpty()) throw ParseException("Empty expression")
      val expr = parseAddSub()
      if (pos < tokens.size) {
        val leftover = peek()
        if (leftover is Token.RParen) {
          throw ParseException("Invalid parentheses")
        }
        throw ParseException("Invalid expression")
      }
      return expr
    }

    private fun parseAddSub(): Expr {
      var left = parseMulDiv()
      while (true) {
        val next = peek()
        if (next is Token.Op && (next.symbol == '+' || next.symbol == '-')) {
          consume()
          val right = parseMulDiv()
          left = Expr.Binary(next.symbol, left, right)
        } else {
          break
        }
      }
      return left
    }

    private fun parseMulDiv(): Expr {
      var left = parseUnary()
      while (true) {
        val next = peek()
        if (next is Token.Op && (next.symbol == '*' || next.symbol == '/')) {
          consume()
          val right = parseUnary()
          left = Expr.Binary(next.symbol, left, right)
        } else {
          break
        }
      }
      return left
    }

    private fun parseUnary(): Expr {
      val next = peek()
      if (next is Token.Op && next.symbol == '+') {
        consume()
        return parseUnary()
      }
      if (next is Token.Op && next.symbol == '-') {
        consume()
        return Expr.UnaryMinus(parseUnary())
      }
      return parsePostfix()
    }

    private fun parsePostfix(): Expr {
      var expr = parsePrimary()
      while (peek() is Token.Percent) {
        consume()
        expr = Expr.Percent(expr)
      }
      return expr
    }

    private fun parsePrimary(): Expr {
      val next = peek() ?: throw ParseException("Invalid expression")
      return when (next) {
        is Token.Number -> {
          consume()
          val bd = next.text.toBigDecimalOrNull() ?: throw ParseException("Invalid number")
          Expr.Literal(bd)
        }
        Token.LParen -> {
          consume()
          if (peek() is Token.RParen) {
            throw ParseException("Empty parentheses")
          }
          val inner = parseAddSub()
          if (peek() !is Token.RParen) {
            throw ParseException("Invalid parentheses")
          }
          consume()
          inner
        }
        Token.RParen -> throw ParseException("Invalid parentheses")
        else -> throw ParseException("Invalid expression")
      }
    }
  }

  private fun eval(expr: Expr): BigDecimal {
    return when (expr) {
      is Expr.Literal -> expr.value
      is Expr.UnaryMinus -> eval(expr.inner).negate(MC)
      is Expr.Percent -> eval(expr.inner).divide(HUNDRED, MC)
      is Expr.Binary -> {
        val l = eval(expr.left)
        when (expr.op) {
          '+' -> {
            if (expr.right is Expr.Percent) {
              val pct = eval(expr.right.inner)
              l.add(l.multiply(pct, MC).divide(HUNDRED, MC), MC)
            } else {
              l.add(eval(expr.right), MC)
            }
          }
          '-' -> {
            if (expr.right is Expr.Percent) {
              val pct = eval(expr.right.inner)
              l.subtract(l.multiply(pct, MC).divide(HUNDRED, MC), MC)
            } else {
              l.subtract(eval(expr.right), MC)
            }
          }
          '*' -> l.multiply(eval(expr.right), MC)
          '/' -> {
            val r = eval(expr.right)
            if (r.compareTo(BigDecimal.ZERO) == 0) {
              throw EvalException("Cannot divide by zero")
            }
            l.divide(r, MC)
          }
          else -> throw EvalException("Unknown operator")
        }
      }
    }
  }
}
