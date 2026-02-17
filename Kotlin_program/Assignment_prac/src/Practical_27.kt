open class Person(var name: String, var age: Int)

class Student(name: String, age: Int, var percentage: Float) : Person(name, age) {
    fun display1() {
        println("Name: $name, Age: $age, Percentage: $percentage")
    }
}

class Employee(name: String, age: Int, var salary: Int) : Person(name, age) {
    fun display2() {
        println("Name: $name, Age: $age, Salary: $salary")
    }
}

fun main() {
    val s = Student("Brijesh", 19, 82.5f)
    val e = Employee("Amit", 25, 30000)

    s.display1()
    e.display2()
}
