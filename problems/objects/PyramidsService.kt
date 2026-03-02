package problems

object PyramidsService {
    fun generatePyramid(digit: Int, symbol: String): String {
        val sky : Char = '-'

        symbol
            ?.takeIf {
                it.length == 1 
                && it.first() != sky
            }
                ?: return "ERROR: Invalid symbol. Please provide a single character that is not '-' and not greater than one."

        return buildString {
            for (i in 1..digit) {
                val spaces = sky.toString().repeat(digit - i)
                val symbols = symbol.repeat(2 * i - 1)
                appendLine(spaces + symbols + spaces)
            }
        }
    }
}