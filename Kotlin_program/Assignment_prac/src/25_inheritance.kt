// Base class
open class Person(
    var name: String,
    var age: Int
)

// Derived class
class Student(
    var rollno: Int,
    name: String,
    age: Int
) : Person(name, age) {

    fun display() {
        println("Roll No: $rollno")
        println("Name: $name")
        println("Age: $age")
    }
}

fun main() {
    val student = Student(101, "Brijesh", 19)
    student.display()
}
