package problems

object CapitalizeService {
    fun capitalize(str: String): String {
        val firstAlphChar = str.indexOfFirst { it.isLetter() }
        if (firstAlphChar == -1) return str
        return str.replaceRange(firstAlphChar, firstAlphChar + 1, str[firstAlphChar].uppercase())
    }
}
