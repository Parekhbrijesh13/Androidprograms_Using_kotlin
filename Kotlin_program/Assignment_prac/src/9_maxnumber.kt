fun main() {

    println("Enter First Number: ")
    val n1 = readLine()!!.toInt()

    println("Enter Second Number: ")
    val n2 = readLine()!!.toInt()

    println("Enter Third Number: ")
    val n3 = readLine()!!.toInt()

    if (n1 >= n2 && n1 >= n3) {
        println("Max Number is $n1")
    } else if (n2 >= n1 && n2 >= n3) {
        println("Max Number is $n2")
    } else {
        println("Max Number is $n3")
    }
}
