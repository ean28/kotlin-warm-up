package problems

import menu.Problem
import menu.ProblemMenu.divider as divider

class CapitalizeProblem : Problem {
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
        divider()
        print("Enter a string to capitalize: ")
        val input = readLine()!!
        println(input + " -> " + capitalize(input))
        divider()
    }
    
    private fun capitalize(str: String): String? {
        val firstAlphChar = str.indexOfFirst { it.isLetter() }
        if (firstAlphChar == -1) return str
        return str.replaceRange(firstAlphChar, firstAlphChar + 1, str[firstAlphChar].uppercase())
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
        divider()
        println("Original String       ->        Capitalized String")
        divider()
        samples.forEach { 
            val original = it.padEnd(24, ' ').padStart(5, ' ')
            println("${original} -> ${capitalize(it)}") 
        }
    }
}