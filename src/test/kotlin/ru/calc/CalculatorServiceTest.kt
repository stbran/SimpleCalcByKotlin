package ru.calc

import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import ru.calc.calculator.Calculator

class CalculatorServiceTest {

    private val mockRepository = mockk<CalculatorRepository>()
    private val calculator = Calculator()
    private val service = CalculatorService(mockRepository, calculator)

    @Test
    fun `add should delegate to calculator and save operation`() {
        val a = 2.0
        val b = 3.0
        val expectedResult = 5.0
        val expectedOperation = "2.0 + 3.0"

        every { mockRepository.saveOperation(expectedOperation, expectedResult) } just runs

        val result = service.add(a, b)

        assertEquals(expectedResult, result)
        verify(exactly = 1) { mockRepository.saveOperation(expectedOperation, expectedResult) }
    }

    @Test
    fun `subtract should delegate to calculator and save operation`() {
        val a = 5.0
        val b = 2.0
        val expectedResult = 3.0
        val expectedOperation = "5.0 - 2.0"

        every { mockRepository.saveOperation(expectedOperation, expectedResult) } just runs

        val result = service.subtract(a, b)

        assertEquals(expectedResult, result)
        verify(exactly = 1) { mockRepository.saveOperation(expectedOperation, expectedResult) }
    }

    @Test
    fun `multiply should delegate to calculator and save operation`() {
        val a = 4.0
        val b = 6.0
        val expectedResult = 24.0
        val expectedOperation = "4.0 × 6.0"

        every { mockRepository.saveOperation(expectedOperation, expectedResult) } just runs

        val result = service.multiply(a, b)

        assertEquals(expectedResult, result)
        verify(exactly = 1) { mockRepository.saveOperation(expectedOperation, expectedResult) }
    }

    @Test
    fun `divide should delegate to calculator and save operation`() {
        val a = 8.0
        val b = 4.0
        val expectedResult = 2.0
        val expectedOperation = "8.0 ÷ 4.0"

        every { mockRepository.saveOperation(expectedOperation, expectedResult) } just runs

        val result = service.divide(a, b)

        assertEquals(expectedResult, result)
        verify(exactly = 1) { mockRepository.saveOperation(expectedOperation, expectedResult) }
    }

    @Test
    fun `divide should throw exception when dividing by zero and not save operation`() {
        val a = 5.0
        val b = 0.0

        assertThrows(IllegalArgumentException::class.java) {
            service.divide(a, b)
        }

        verify(exactly = 0) { mockRepository.saveOperation(any(), any()) }
    }
}
