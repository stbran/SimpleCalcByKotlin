package ru.homework

fun main() {
    val words = listOf("Аист", "Арбуз", "Огр", "Хром", "Пенек")

    val groupedByLength = words
        .filter { it.startsWith('А') }
        .groupBy { it.length }
        .mapValues { it.value.size }

    groupedByLength.forEach { (length, count) ->
        println("Слова длиной $length букв: $count шт.")
    }
}