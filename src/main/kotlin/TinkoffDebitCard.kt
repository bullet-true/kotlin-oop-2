class TinkoffDebitCard: DebitCard() {
    // Добавлена реализация начисления кешбека (сразу же) при покупках (1%) и потенциального кешбека при тратах более 10_000
    private var cashback = 0.0
    private var totalSpending = 0.0 // общие траты по карте
    private var possibleCashback = 0.0 // сумма всего кешбека, на покупки свыше 10_000

    override fun pay(money: Double): Boolean {
        super.pay(money)
        if (isPayed) {
            cashback += money * 0.01 // кешбек 1%
            balance += money * 0.01
            totalSpending += money // для
            println("Начислен кешбек за данную покупку в количестве ${money * 0.01} (1%)")

            // если траты начинают превышать 10_000, то на каждую следующую покупку начисляется кешбек 5%
            if (totalSpending >= 10_000.0) {
                balance += money * 0.05
                possibleCashback += money * 0.05
                println("Начислен кешбек $possibleCashback (5%) на покупки свыше $totalSpending, ")
            }
        }
        return isPayed
    }

    override fun getInfo() {
        println(
            "INFO. Дебетовая карта. Текущий баланс $balance. Всего потрачено: $totalSpending. " +
            "Общий кешбек составил: ${cashback + possibleCashback}"
        )
    }
}