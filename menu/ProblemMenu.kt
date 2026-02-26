package menu

import problems.*

enum class FillerLines {
    REVERSE, NORMAL
}

object ProblemMenu {

    val problems: List<Problem> = 
    listOf(
        CapitalizeProblem(),
        BiasProblem(),
        CipherProblem(),
        //PyramidsProblem(),
        //FormatterProblem()
        )

    fun displayMenu() {
        println()
        println("••••••••••••••••••••••••••••••")
        println("Kotlin Problems Warm-Up")
        println("••••••••••••••••••••••••••••••")
        println("Select a problem to execute:")
        println("0. Exit")
        problems.forEach { println("${it.id}. ${it.title}") }
    }
    fun filler(direction: FillerLines ) {
        val lines: List<String> = 
        listOf(
            "=====",
            "=========",
            "=============",
            "=================",
            "=====================",
            "========================="
        )
        val output = when (direction) {
            FillerLines.REVERSE -> lines.reversed()
            FillerLines.NORMAL -> lines
        }
        output.forEach { println(it) }
    }

    fun executeProblem(id: Int) {
        val problem = problems.find { it.id == id }
        if (problem != null) {
            println("Executing: ${problem.title}")
            println(problem.description)
            problem.execute()
        } else {
            println("ERROR: Problem with ID $id not found.")
        }
    }
    fun divider() {
        println("--------------------------------------------------")
    }

}