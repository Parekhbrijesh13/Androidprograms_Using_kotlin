fun main(){

    print("Enter first Value:")
    val x = readLine()!!.toInt()

    print("Enter second Value:")
    val y = readLine()!!.toInt()

    add(x,y)

}

fun add(a : Int, b : Int) {
    val res = a + b
    println("ADDITION IS $res")
}