package io

interface Console {
    fun readLine(): String?
    fun print(s: String)
    fun println(s: String = "")
}

class StdConsole : Console {
    override fun readLine(): String? = kotlin.io.readLine()
    override fun print(s: String) = kotlin.io.print(s)
    override fun println(s: String) = kotlin.io.println(s)
}