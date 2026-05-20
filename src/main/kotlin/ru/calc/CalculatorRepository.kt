package ru.calc

interface CalculatorRepository {
    fun saveOperation(operation: String, result: Double)
    fun getHistory(): List<OperationRecord>
}

data class OperationRecord(
    val operation: String,
    val result: Double,
    val timestamp: Long = System.currentTimeMillis()
)