open class BankAccount{
    private var balance : Double = 0.0


    fun deposit(amount: Double) {
        if(amount > 0){
            balance += amount
            println("Deposited $amount")
        }
    }

    fun withdraw(amount: Double) {
        if(amount > 0 && amount <= balance){
            balance -= amount
            println("Withdrawed $amount")
        }
        else{
            println("Insuffiecient balance")
        }
    }

    fun display(){
        println("Current Balance: $balance")
    }
}

fun main(){
    val account = BankAccount()
    account.deposit(10000.0)
    account.withdraw(5000.0)
    account.display()
}