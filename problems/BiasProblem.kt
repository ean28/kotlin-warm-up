package problems

import io.Console
import menu.Problem
import menu.divider

// since we injected console in main, we can use it here without worrying about how to get it
class BiasProblem(private val console: Console) : Problem {
    // console is a property of the class, so we can use it in all methods without passing it as a parameter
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
        divider(console)
        console.print("Enter a sequence of whole numbers (end with $): ")
        val input = console.readLine()!!
        console.println(input + " -> " + BiasService.numbersMaleAndFemale(input))
        divider(console)
    }

    private fun header() {
        val samples : List<String> = 
        listOf(
            "1 2 3 4 5 6 7 8 9 $", 
            " ", 
            "12 11 10 18 19 17 21 24 13 $", 
            "0 8 16 24 32 2 34 29 1 $ 23 54"
            )
        divider(console)
        console.println("Original List         ->        Sort of a Bias")
        divider(console)
        samples.forEach { 
            val original = it.padEnd(29, ' ').padStart(5, ' ')
            console.println("${original} -> ${BiasService.numbersMaleAndFemale(it)}")
        }
    }
}