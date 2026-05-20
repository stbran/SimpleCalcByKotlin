package ru.homework

data class Person(val name: String, val age: Int)

fun main() {
    val people = listOf(
        Person("Петя", 25),
        Person("Вася", 30),
        Person("Даша", 25),
        Person("Женя", 30),
        Person("Алексей", 20)
    )

    val ageGroups = people.groupBy { it.age }
        .mapValues { it.value.size }

    ageGroups.forEach { (age, count) ->
        println("Возраст $age: $count человека")
    }
}