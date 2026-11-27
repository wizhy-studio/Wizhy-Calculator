package com.example.domain.math

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MathEngineTest {
  private fun assertEval(expected: String, expr: String) {
    val result = MathEngine.evaluate(expr)
    assertTrue("Expected Success for '$expr' but got $result", result is EvalResult.Success)
    assertEquals(expected, (result as EvalResult.Success).formatted)
  }

  private fun assertError(expr: String) {
    val result = MathEngine.evaluate(expr)
    assertTrue("Expected Error for '$expr' but got $result", result is EvalResult.Error)
  }

  @Test
  fun mandatoryBasicQaCases() {
    assertEval("95", "25 + 35 × 2")
    assertEval("120", "(25 + 35) × 2")
    assertEval("25", "100 ÷ 4")
    assertEval("-10", "10 − 20")
    assertEval("25", "5 × 5")
    assertError("10 ÷ 0")
    assertEval("0.3", "0.1 + 0.2")
    assertError("1.2.3 + 4")
    assertError("(25 + 35")
    assertError("25 + 35)")
    assertError("()")
    val large = MathEngine.evaluate("999999999999 × 999999999999")
    assertTrue(large is EvalResult.Success)
  }

  @Test
  fun percentageSemanticsAreConsistent() {
    assertEval("110", "100 + 10%")
    assertEval("90", "100 − 10%")
    assertEval("10", "100 × 10%")
    assertEval("1000", "100 ÷ 10%")
    assertEval("0.5", "50%")
    assertEval("220", "(100 + 10%) × 2")
  }

  @Test
  fun implicitMultiplicationAndUnaryOperatorsWork() {
    assertEval("14", "2(3 + 4)")
    assertEval("35", "(2 + 3)(4 + 3)")
    assertEval("-15", "−5 × 3")
    assertEval("15", "−5 × −3")
  }
}
