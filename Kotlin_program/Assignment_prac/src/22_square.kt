fun main(){

    println("Enter a number:")
    var num = readLine()!!.toInt()
    square(num)
}

fun square(x:Int){
    var res = x*x
    println("The square of $x is $res")
}

