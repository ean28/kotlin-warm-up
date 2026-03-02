import menu.ProblemMenu
import menu.FillerLines as lines
import menu.filler
import menu.divider
import problems.*
import registry.ProblemRegistry
import io.StdConsole
import io.Console

fun main() {
    menu()
}

fun menu() {
    val console: Console = StdConsole()
    val registry = ProblemRegistry()

    //inject dependency of console at once (DI) and register problems 
    registry.register(CapitalizeProblem(console))
    registry.register(BiasProblem(console))
    registry.register(CipherProblem(console))
    registry.register(PyramidsProblem(console))

    val problems = registry.all()
    val problemMenu = ProblemMenu(problems, console)
    
    while (true) {
        problemMenu.displayMenu()
        divider(console)
        console.print("Please select a problem set to view the answer (1-6): ")
        val input = console.readLine()!!.trim().toIntOrNull() ?: -1
        when (input) {
            0 -> {
                console.println("Exiting the program. Goodbye!")
                return
            }
            in 1..problems.size -> {
                clearScreen(console)
                filler(lines.NORMAL, console)
                problemMenu.executeProblem(input)
                filler(lines.REVERSE, console)
            }
            else -> console.println("ERROR: Invalid input. Please enter a number between 0 and ${problems.size}.")
        }
    }
}

fun clearScreen(console: Console) {
    console.print("\u001b[H\u001b[2J")
    System.out.flush()
}