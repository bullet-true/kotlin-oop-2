class SberDebitCard: DebitCard() {
    // Добавлена реализация начисления кешбека сразу при покупках (1%)
    private var cashback = 0.0

    override fun pay(money: Double): Boolean {
        super.pay(money)
        if (isPayed) {
            cashback += money * 0.01 // кешбек 1%
            balance += money * 0.01
            println("Начислен кешбек за данную покупку в количестве ${money * 0.01} (1%)")
        }
        return isPayed
    }

    override fun getInfo() {
        println("INFO. Дебетовая карта. Баланс $balance. Всего начислен кешбек в количестве: $cashback")
    }
}