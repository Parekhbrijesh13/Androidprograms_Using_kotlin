open class Person(var name: String, var age: Int)

open class Student(name: String, age: Int, var rollNo: Int) : Person(name, age)

class Result(name: String, age: Int, rollNo: Int, var percentage: Float)
    : Student(name, age, rollNo) {

    fun display() {
        println("Roll No: $rollNo")
        println("Name: $name")
        println("Age: $age")
        println("Percentage: $percentage")
    }
}

fun main() {
    val r = Result("Brijesh", 19, 101, 85.5f)
    r.display()
}
