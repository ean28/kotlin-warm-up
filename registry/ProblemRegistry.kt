package registry

import menu.Problem

class ProblemRegistry {
    private val mutable = mutableListOf<Problem>()

    fun register(problem: Problem) {
        mutable += problem
    }

    fun all(): List<Problem> = mutable.toList()
}
