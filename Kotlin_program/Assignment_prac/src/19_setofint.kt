fun main(){

    var numbers = mutableSetOf(10,20,30,40,50)
    println(numbers)

    numbers.add(70)
    println(numbers)

    for(i in numbers){
        println(i)
    }

}