package problems

import menu.Problem
import menu.ProblemMenu.divider as divider

class CipherProblem : Problem {
    override val id: Int
        get() = 3
    override val title: String
        get() = "Shift Cipher"
    override val description: String
        get() = 
        """
        Display the deciphered message retaining all non-letter characters in the message. 
        \nIf the secret shift key is invalid, simply display \"Invalid secret shift key\".
        """
    override fun execute() {
        header()
        divider()
        print("Enter a message to decipher: ")
        val message = readLine()!!
        print("Enter the secret shift key (e.g., R3 for right shift of 3, L5 for left shift of 5): ")
        val key = readLine()!!
        println(shiftCipher(message, key))
        divider()
    }
    private fun header() {
        val samples : List<Pair<String, String>> = 
        listOf(
            "Hello, World!" to "R3",
            "xunu nluhmgcmmcih mnuln: jliwyyx ni mywnil t6. yrjywn fulay junlifm ufiha nby qus. yhx." to "l6",
            "fvezs xieq eaemxmrk ibxvegxmsr ex wigxsv b19. wxexyw: yrhixigxih" to "r4",
            "krvwloh sdwurov ghwhfwhg lq vhfwru a19. eudyr whdp prylqj wr hawudfwlrq vlwh e lq vhfwru b12." to "l49",
            "[!Invalid Key : X5]" to "X5",
            "[!Another Invalid Key : R-3]" to "R-3"
            )
        divider()
        println("Original Message       ->        Deciphered Message")
        divider()
        samples.forEach { 
            val original = it.first.padEnd(97, ' ').padStart(5, ' ')
            println("${original} -> ${shiftCipher(it.first, it.second)}") 
        }
    }

    private fun shiftCipher(message: String, key: String): String {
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