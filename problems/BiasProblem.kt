package problems

import menu.Problem
import menu.ProblemMenu.divider as divider

class BiasProblem : Problem {
    override val id: Int
        get() = 2
    override val title: String
        get() = "Sort of a Bias"
    override val description: String
        get() = 
        """
        Given a set of whole numbers, arrange the set according to Pythagoras\’ preference. 
        \nInput will consist of a sequence of whole numbers and will end upon receiving a dollar ($) symbol.
        """
        
    override fun execute() {
        header()
        divider()
        print("Enter a sequence of whole numbers (end with $): ")
        val input = readLine()!!
        println(input + " -> " + numbersMaleAndFemale(input))
        divider()
    }

    private fun header() {
        val samples : List<String> = 
        listOf(
            "1 2 3 4 5 6 7 8 9 $", 
            " ", 
            "12 11 10 18 19 17 21 24 13 $", 
            "0 8 16 24 32 2 34 29 1 $ 23 54"
            )
        divider()
        println("Original List         ->        Sort of a Bias")
        divider()
        samples.forEach { 
            val original = it.padEnd(29, ' ').padStart(5, ' ')
            println("${original} -> ${numbersMaleAndFemale(it)}")
        }
    }

    private fun numbersMaleAndFemale(str: String): String {
        val (even, odd) = str.split(" ")
            .takeWhile { it != "$" }
            .mapNotNull(String::toIntOrNull)
            .partition { it % 2 == 0 }

        return buildString {
            append("${even.joinToString(", ")} ${odd.joinToString(", ")}")
        }
    }
}