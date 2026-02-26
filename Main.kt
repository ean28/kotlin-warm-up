import menu.ProblemMenu
import menu.FillerLines as lines
import menu.ProblemMenu.divider as divider

fun main() {
    menu()
}

fun menu() {
    while (true) {
        ProblemMenu.displayMenu()
        divider()
        print("Please select a problem set to view the answer (1-6): ")
        val input = readLine()!!.trim().toIntOrNull() ?: -1
        when (input) {
            0 -> {
                println("Exiting the program. Goodbye!")
                return
            }
            in 1..ProblemMenu.problems.size -> {
                clearScreen()
                ProblemMenu.filler(lines.NORMAL)
                ProblemMenu.executeProblem(input)
                ProblemMenu.filler(lines.REVERSE)
            }
            else -> println("ERROR: Invalid input. Please enter a number between 0 and ${ProblemMenu.problems.size}.")
        }
    }
}

fun clearScreen() {
    print("\u001b[H\u001b[2J")
    System.out.flush()
}