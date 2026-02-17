fun main(){

    var i =0
    var evensum =0

    println("Even number between 1 TO 10:")

    while(i<10){
        i++
        if(i%2==0){
            println("$i")
            evensum+=i
        }
    }

    println("Sum of even number is ${evensum}")
}