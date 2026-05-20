package ru.calc

import ru.calc.calculator.Calculator

class CalculatorService(
    private val repository: CalculatorRepository,
    private val calculator: Calculator = Calculator()
) {

    fun add(a: Double, b: Double): Double {
        val result = calculator.add(a, b)
        repository.saveOperation("$a + $b", result)
        return result
    }

    fun subtract(a: Double, b: Double): Double {
        val result = calculator.subtract(a, b)
        repository.saveOperation("$a - $b", result)
        return result
    }

    fun multiply(a: Double, b: Double): Double {
        val result = calculator.multiply(a, b)
        repository.saveOperation("$a × $b", result)
        return result
    }

    fun divide(a: Double, b: Double): Double {
        val result = calculator.divide(a, b)
        repository.saveOperation("$a ÷ $b", result)
        return result
    }

    fun getHistory(): List<OperationRecord> = repository.getHistory()
}
