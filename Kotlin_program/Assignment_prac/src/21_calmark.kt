fun main() {

    print("Enter Your First Sub Mark: ")
    val x = readLine()!!.toInt()

    print("Enter Your Second Sub Mark: ")
    val y = readLine()!!.toInt()

    print("Enter Your Third Sub Mark: ")
    val z = readLine()!!.toInt()

    calcy(x, y, z)
}

fun calcy(a: Int, b: Int, c: Int) {
    val total = a + b + c
    println("Total Number: $total")

    var per = total/3
    println("Percentage: $per%")

}
