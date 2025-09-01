abstract class BankCard {
    protected abstract var balance: Double
    protected var isPayed = false // для проверки, совершен платеж или нет
    protected var isAdded = false // для проверки, зачислены ли деньги на счет

    abstract fun addMoney(money: Double)
    abstract fun pay(money: Double): Boolean
    abstract fun getBalance()
    abstract fun getInfo()
}