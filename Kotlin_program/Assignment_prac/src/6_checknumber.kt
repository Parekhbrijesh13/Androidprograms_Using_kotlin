fun main(){

    print("Enter a One Integer Number:")
    var n1 = readLine()!!.toInt()

    if(n1>0){
        println("$n1 is a Positive number")
    }
    else if(n1<0){
        println("$n1 is a Negative number")
    }
    else{
        println("$n1 is a Zero number")
    }
}