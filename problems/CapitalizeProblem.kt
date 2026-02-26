package problems

import io.Console
import menu.Problem
import menu.divider

class CapitalizeProblem(private val console: Console) : Problem {
    override val id: Int
        get() = 1
    override val title: String
        get() = "Learning to Capitalize"
    override val description: String
        get() = 
        """
        Given a single-line input string, capitalize the first letter of each word. 
        All input will contain at least one character.
        """
    override fun execute() {
        header()
        divider(console)
        console.print("Enter a string to capitalize: ")
        val input = console.readLine()!!
        console.println(input + " -> " + CapitalizeService.capitalize(input))
        divider(console)
    }
    
    private fun header() {
        val samples : List<String> = 
        listOf(
            "hello world!", 
            "",
            "12959 2", 
            "'cos it's complicated", 
            "Oh nO!"
            )
        divider(console)
        console.println("Original String       ->        Capitalized String")
        divider(console)
        samples.forEach { 
            val original = it.padEnd(24, ' ').padStart(5, ' ')
            console.println("${original} -> ${CapitalizeService.capitalize(it)}") 
        }
    }
}
