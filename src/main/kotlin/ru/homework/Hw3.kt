package ru.homework

data class HttpRequest(
    val method: String,
    val url: String,
    val headers: Map<String, String>,
    val body: String?
)

class HttpRequestBuilder {
    private var url: String = ""
    private val headers: MutableMap<String, String> = mutableMapOf()
    private var body: String? = null

    fun url(url: String) {
        this.url = url
    }

    fun header(block: HeaderBuilder.() -> Unit) {
        HeaderBuilder().apply(block).headers.forEach { (key, value) ->
            headers[key] = value
        }
    }

    fun body(body: String) {
        this.body = body
    }

    fun build(method: String): HttpRequest {
        return HttpRequest(method, url, headers, body)
    }
}

class HeaderBuilder {
    val headers: MutableMap<String, String> = mutableMapOf()

    fun contentType(value: String) = headers.put("Content-Type", value)
    fun authorization(value: String) = headers.put("Authorization", value)
    fun accept(value: String) = headers.put("Accept", value)
    fun customHeader(name: String, value: String) = headers.put(name, value)
}

fun post(block: HttpRequestBuilder.() -> Unit): HttpRequest = HttpRequestBuilder().apply(block).build("POST")
fun get(block: HttpRequestBuilder.() -> Unit): HttpRequest = HttpRequestBuilder().apply(block).build("GET")
fun put(block: HttpRequestBuilder.() -> Unit): HttpRequest = HttpRequestBuilder().apply(block).build("PUT")
fun delete(block: HttpRequestBuilder.() -> Unit): HttpRequest = HttpRequestBuilder().apply(block).build("DELETE")

fun main() {
    val request = post {
        url("https://api.example.com/users")
        header {
            contentType("application/json")
            authorization("Bearer abc123")
            accept("application/json")
            customHeader("X-Client", "mobile")
        }
        body("""{"name": "John", "age": 30}""")
    }

    println(request)
}