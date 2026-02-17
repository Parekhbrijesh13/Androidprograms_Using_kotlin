fun main(){

    println("Enter a Number Which You Want To know Even Or Odd:")
    val n = readLine()!!.toInt()

    if(n%2==0){
        println("Number is Even")
    }
    else{
        println("Number is Odd ")
    }
}