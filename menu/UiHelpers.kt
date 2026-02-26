package menu

import io.Console

enum class FillerLines {
    REVERSE, NORMAL
}

fun divider(console: Console) {
    console.println("--------------------------------------------------")
}

fun filler(direction: FillerLines, console: Console) {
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
    output.forEach { console.println(it) }
}
