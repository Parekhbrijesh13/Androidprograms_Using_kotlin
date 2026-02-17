fun main(){

    print("Enter value A:")
    var a = readLine()!!.toInt()

    println("Enter value B:")
    var b = readLine()!!.toInt()

    var c = 0

    println("value of A: $a")
    println("value of B: $b")

    c = a
    a = b
    b = c


    println("After Swaping Value:")

    println("value of A: $a")
    println("value of B: $b")
}