open class Parent {
    open fun display() {
        println("Parent display method")
    }
}

class Child : Parent() {
    override fun display() {
        super.display()
        println("Child display method")
    }
}

fun main() {
    val c = Child()
    c.display()
}
