package problems

import io.Console
import menu.Problem
import menu.divider

class CipherProblem(private val console: Console) : Problem {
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
        divider(console)
        console.print("Enter a message to decipher: ")
        val message = console.readLine()!!
        console.print("Enter the secret shift key (e.g., R3 for right shift of 3, L5 for left shift of 5): ")
        val key = console.readLine()!!
        console.println(CipherService.shiftCipher(message, key))
        divider(console)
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
        divider(console)
        console.println("Original Message       ->        Deciphered Message")
        divider(console)
        samples.forEach { 
            val original = it.first.padEnd(97, ' ').padStart(5, ' ')
            console.println("${original} -> ${CipherService.shiftCipher(it.first, it.second)}") 
        }
    }


}