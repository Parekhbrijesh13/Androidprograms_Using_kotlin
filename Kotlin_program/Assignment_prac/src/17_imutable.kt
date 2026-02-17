fun main(){

    var citys = mapOf(1 to "Amreli", 2 to "Ahemdabad", 3 to "Rajkot")
    //println(citys)

    println("KEY\tCITY")

    for(i in citys){
        print(i.key)
        println(": " + i.value)
    }

}