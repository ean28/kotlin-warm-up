package menu

import io.Console

class ProblemMenu(private val problems: List<Problem>, private val console: Console) {

    fun displayMenu() {
        console.println()
        console.println("••••••••••••••••••••••••••••••")
        console.println("Kotlin Problems Warm-Up")
        console.println("••••••••••••••••••••••••••••••")
        console.println("Select a problem to execute:")
        console.println("0. Exit")
        problems.forEach { console.println("${it.id}. ${it.title}") }
    }

    fun executeProblem(id: Int) {
        val problem = problems.find { it.id == id }
        if (problem != null) {
            console.println("Executing: ${problem.title}")
            console.println(problem.description)
            problem.execute()
        } else {
            console.println("ERROR: Problem with ID $id not found.")
        }
    }

}