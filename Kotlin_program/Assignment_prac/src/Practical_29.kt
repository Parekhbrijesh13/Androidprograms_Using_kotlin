abstract class Shape {
    abstract fun area()
}

class Rectangle(var l: Int, var w: Int) : Shape() {
    override fun area() {
        println("Area = ${l * w}")
    }
}

fun main() {
    val r = Rectangle(10, 5)
    r.area()
}
