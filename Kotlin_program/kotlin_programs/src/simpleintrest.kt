fun main() {
    print("Enter Principal amount: ")
    val p = readLine()!!.toDouble()

    print("Enter Rate of interest: ")
    val r = readLine()!!.toDouble()

    print("Enter Time (in years): ")
    val t = readLine()!!.toDouble()

    val si = (p * r * t) / 100

    println("Simple Interest is: $si")
}
