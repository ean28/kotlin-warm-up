package problems

object CipherService {
    fun shiftCipher(message: String, key: String): String {
        val directions : List<Char> = listOf('R', 'L')

        key
            ?.takeIf {
                it.length >= 2
                && it[0].uppercaseChar() in directions
                && it.drop(1).all(Char::isDigit)
            }
                ?: return "Invalid secret shift key"
        return buildString {
            val shift = key.drop(1).toInt()
            val direction = key[0].uppercaseChar()
            val actualShift = if (direction == 'L') shift else -shift

            message.forEach { char ->
                when {
                    char.isUpperCase() -> append('A' + (char - 'A' + actualShift + 26) % 26)
                    char.isLowerCase() -> append('a' + (char - 'a' + actualShift + 26) % 26)
                    else -> append(char)
                }
            }
        }
    }
}
