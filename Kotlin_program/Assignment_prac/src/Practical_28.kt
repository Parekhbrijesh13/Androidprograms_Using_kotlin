interface Mydate {
    val date1: String
}

interface Mytime {
    val time1: String
}

class Mycalendar(override val date1: String, override val time1: String)
    : Mydate, Mytime {

    fun display() {
        println("Date: $date1")
        println("Time: $time1")
    }
}

fun main() {
    val cal = Mycalendar("07-02-2026", "10:30 AM")
    cal.display()
}
