fun main(){

    print("Enter number for check month (1 TO 12)")
    var n1 = readLine()!!.toInt()

    when(n1){
        1 -> println("JANUARY")
        2 -> println("FEBRUARY")
        3 -> println("MARCH")
        4 -> println("APRIL")
        5 -> println("MAY")
        6 -> println("JUN")
        7 -> println("JULY")
        8 -> println("AUGUEST")
        9 -> println("SEPTEMBER")
        10 -> println("OCTOBER")
        11 -> println("NOVEMBER")
        12 -> println("DECEMBER")
        else -> println("invalid input")
    }
}