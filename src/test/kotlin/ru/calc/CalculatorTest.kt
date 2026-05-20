package ru.calc

import io.qameta.allure.Description
import io.qameta.allure.Story
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test
import ru.calc.calculator.Calculator


@Story("Калькулятор: базовые операции")
class CalculatorTest {

    private val calculator = Calculator()

    @Test
    @Description("Проверка сложения двух положительных чисел")
    fun `add should correctly sum two positive numbers`() {
        assertEquals(7.0, calculator.add(3.0, 4.0))
    }

    @Test
    @Description("Проверка сложения отрицательного и положительного числа")
    fun `add should correctly sum negative and positive numbers`() {
        assertEquals(-1.0, calculator.add(-5.0, 4.0))
    }

    @Test
    @Description("Проверка сложения двух отрицательных чисел")
    fun `add should correctly sum two negative numbers`() {
        assertEquals(-8.0, calculator.add(-3.0, -5.0))
    }

    @Test
    @Description("Проверка вычитания двух чисел")
    fun `subtract should correctly subtract two numbers`() {
        assertEquals(5.0, calculator.subtract(10.0, 5.0))
        assertEquals(-3.0, calculator.subtract(2.0, 5.0))
    }

    @Test
    @Description("Проверка умножения двух чисел")
    fun `multiply should correctly multiply two numbers`() {
        assertEquals(12.0, calculator.multiply(3.0, 4.0))
        assertEquals(0.0, calculator.multiply(5.0, 0.0))
        assertEquals(-15.0, calculator.multiply(-3.0, 5.0))
    }

    @Test
    @Description("Проверка деления двух чисел")
    fun `divide should correctly divide two numbers`() {
        assertEquals(4.0, calculator.divide(12.0, 3.0))
        assertEquals(2.5, calculator.divide(5.0, 2.0))
        assertEquals(-2.0, calculator.divide(-6.0, 3.0))
    }

    @Test
    @Description("Проверка исключения при делении на ноль")
    fun `divide should throw exception when dividing by zero`() {
        val exception = assertThrows(IllegalArgumentException::class.java) {
            calculator.divide(10.0, 0.0)
        }
        assertEquals("Деление на ноль невозможно", exception.message)
    }

    @Test
    @Description("Проверка деления с десятичным результатом")
    fun `divide should handle division with decimal result`() {
        assertEquals(0.3333333333333333, calculator.divide(1.0, 3.0), 0.000000001)
    }
}
