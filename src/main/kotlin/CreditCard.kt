abstract class CreditCard(creditLimitArg: Double): BankCard() {
    protected val creditLimit = maxOf(creditLimitArg, 0.0) // кредитный лимит устанавливается при создании карты
    protected var creditBalance = creditLimit // кредитный баланс
    protected var ownBalance = 0.0 // при создании карты собственный баланс равен нулю
    override var balance: Double
        get() = creditBalance + ownBalance
        set(value) {
            throw UnsupportedOperationException("Невозможно установить баланс карты напрямую")
        }

    override fun addMoney(money: Double) {
        isAdded = false
        if (money > 0) {
            val newCreditBalance = minOf(creditBalance + money, creditLimit)
            val difference = newCreditBalance - creditBalance
            creditBalance = newCreditBalance
            ownBalance += money - difference
            isAdded = true
            println("Карта пополнена на $money")
        } else {
            println("Введена неверная сумма пополнения")
        }
    }

    override fun pay(money: Double): Boolean {
        isPayed = false
        if (money > 0) {
            if (ownBalance >= money) {
                ownBalance -= money
                isPayed = true
                println("Совершена покупка на $money")
            }

            if (ownBalance < money) {
                val checkCreditBalance = creditBalance - (money - ownBalance)
                if (checkCreditBalance < 0) {
                    println("Недостаточно средств на карте для совершения покупки")
                } else if (checkCreditBalance > 0) {
                    creditBalance = creditLimit - (money - ownBalance)
                    ownBalance = 0.0
                    isPayed = true
                    println("Совершена покупка на $money")
                } else {
                    creditBalance -= money
                    ownBalance = 0.0
                    isPayed = true
                    println("Совершена покупка на $money")
                }
            }
        } else {
            println("Введена некорректная сумма покупки")
        }
        return isPayed
    }

    override fun getBalance() {
        println("Баланс кредитной карты $balance")
    }
}