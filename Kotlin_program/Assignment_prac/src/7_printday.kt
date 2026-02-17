fun main(){

    println("Enter Your Choice for check Day (1 TO 7):")
    val choice = readLine()!!.toInt()

    when(choice){
        1 -> println("MONDAY")
        2 -> println("TUESDAY")
        3 -> println("WEDNESDAY")
        4 -> println("THURSDAY")
        5 -> println("FRIDAY")
        6 -> println("SATURDAY")
        7 -> println("SUNDAY")
        else -> println("Invalid Input")

    }
}