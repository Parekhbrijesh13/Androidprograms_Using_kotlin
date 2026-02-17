fun main(){

    var cities = mutableListOf("Ahemdabad","Rajkot","Amreli")
    println(cities)
    println("Total sixe of cities " + cities.size)

    cities.add(1, "Baroda")
    cities.add(2, "junagadh")

    println(cities)

}