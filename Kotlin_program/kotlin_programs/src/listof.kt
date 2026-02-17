// MUTABLE LIST OF



fun main(){

    var names = mutableListOf<String>("Brijesh","Karan","Ankit")
    println(names)

    names.add("Bhavin")
    println(names)

    names[1] = "Tejas"
    println(names)

    names.remove("Karan")
    println(names)

    names.removeAt(1)
    println(names)

    println("ALL NAMES")
    for(i in names){
        println(i)
    }

    names.clear()
}