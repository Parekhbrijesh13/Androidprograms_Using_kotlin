fun main() {
    print("Enter a number: ")
    val n = readLine()!!.toInt()

    var i = 1
    var fact = 1

    while (i <= n) {
        fact *= i
        i++
    }

    println("Factorial of $n is $fact")
}
