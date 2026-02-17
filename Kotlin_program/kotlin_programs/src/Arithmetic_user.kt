fun main(){

    println("Enter First Integer Number:")
    val num1 = readLine()!!.toInt()

    println("Enter Second Integer Number:")
    val num2 = readLine()!!.toInt()

    println("ADDITION OF $num1 + $num2 = ${num1 + num2}")
    println("SUBSTRACTION OF $num1 - $num2 = ${num1 - num2}")
    println("MULTIPLICATION OF $num1 * $num2 = ${num1 * num2}")
    println("DIVISION OF $num1 / $num2 = ${num1 / num2}")
}