package problems

object BiasService {
    fun numbersMaleAndFemale(str: String): String {
        val (even, odd) = str.split(" ")
            .takeWhile { it != "$" }
            .mapNotNull(String::toIntOrNull)
            .partition { it % 2 == 0 }

        return buildString {
            append("${even.joinToString(", ")} ${odd.joinToString(", ")}")
        }
    }
}
