fun main(){

    println("Enter a Year Which You Want To know Leap Or not")
    val n = readLine()!!.toInt()

    if(n%4==0){
        println("Year is Leapyear")
    }
    else{
        println("year is Not Leapyear ")
    }
}