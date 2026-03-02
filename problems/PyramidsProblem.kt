package problems

import io.Console
import menu.Problem
import menu.divider

class PyramidsProblem(private val console: Console) : Problem {
    override val id: Int
        get() = 4
        
    override val title: String
        get() = "Pyramids of Naga'setti"

    override val description: String
        get() =
        """
        Print a pyramid of height N using the character C and use the character '-' to represent the sky. 
        The pyramid should be centered, and each level should be symmetric.
        """

    override fun execute() {
        header()
        divider(console)
        console.print("Enter the height and type of pyramid (e.g., 5 #): ")
        val input = console.readLine()!!
        val parts = input.split(" ")
        parts.takeIf {
            it.size == 2
        }.let {
            val height = it?.get(0)?.toIntOrNull()
            val symbol = it?.get(1)
            if (height != null && symbol != null) {
                console.println(PyramidsService.generatePyramid(height, symbol))
            } else {
                console.println("ERROR: Invalid input. Please enter a valid height and a single character for the pyramid.")
            }
        } ?: console.println("ERROR: Invalid input format. Please enter the height followed by a single character.")
    }

    private fun header(){
        val samples : List<Pair<Int, String>> = 
        listOf(
            5 to "#",
            4 to "@",
            2 to "*"
        )
        divider(console)
        console.println("Original Message       ->        Deciphered Message")
        divider(console)
        samples.forEach {
            val original = it.toString().padEnd(20, ' ').padStart(5, ' ')
            console.println("${original} -> ")
            console.println("${PyramidsService.generatePyramid(it.first, it.second)}") 
        }
    }
}