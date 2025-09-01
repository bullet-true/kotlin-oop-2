abstract class DebitCard: BankCard() {
    override var balance: Double = 0.0 // при создании карты собственный баланс равен нулю
    override fun addMoney(money: Double) {
        if (money > 0) {
            balance += money
            println("Карта пополнена на $money")
        } else {
            println("Введена неверная сумма пополнения")
        }
    }

    override fun pay(money: Double): Boolean {
        isPayed = false
        if (money > 0) {
            if (balance >= money) {
                balance -= money
                isPayed = true
                print("Совершена покупка на $money. ")
            } else {
                println("Недостаточно средств на карте для совершения покупки")
            }
        } else {
            println("Введена некорректная сумма покупки")
        }
        return isPayed
    }

    override fun getBalance() {
        println("Баланс дебетовой карты: $balance")
    }
}