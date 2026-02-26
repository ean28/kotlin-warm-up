package menu

interface Problem {
    val id : Int
    val title : String
    val description : String
    fun execute()
}