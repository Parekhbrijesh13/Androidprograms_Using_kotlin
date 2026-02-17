fun main(){

    print("Enter value A:")
    var a = readLine()!!.toInt()

    println("Enter value B:")
    var b = readLine()!!.toInt()

    println("value of A: $a")
    println("value of B: $b")

   a = a + b
   b = a - b
   a = a - b

    println("After Swaping Value:")

    println("value of A: $a")
    println("value of B: $b")
}