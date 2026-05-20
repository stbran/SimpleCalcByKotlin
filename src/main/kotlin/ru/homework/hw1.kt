package ru.homework

fun <T, R> transformCollection(collection: Collection<T>, transformer: (T) -> R): List<R> {
    val result = mutableListOf<R>()
    for (item in collection) {
        result.add(transformer(item))
    }
    return result
}

fun toUppercase(text: String): String {
    return text.uppercase()
}

fun main() {
    val words = listOf("hello", "world", "kotlin", "programming")
    val uppercaseWords = transformCollection(words, ::toUppercase)
    println(uppercaseWords)
}