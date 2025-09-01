class SberCreditCard(creditLimitArg: Double): CreditCard(creditLimitArg) {
    // Добавлена реализация начисления бонусов "спасибо" с каждой покупки
    private var spasibo = 0.0

    override fun pay(money: Double): Boolean {
        super.pay(money)
        if (isPayed) {
            spasibo += money * 0.015
            println("Начислено ${money * 0.015} бонусов <Спасибо>.")
        }
        return isPayed
    }

    override fun getInfo() {
        println(
            "INFO. Баланс кредитной карты: $balance. " +
            "Из них кредитные средства: $creditBalance, собственные средства: $ownBalance. " +
            "Кредитный лимит по карте: $creditLimit." +
            "\nВсего бонусов <Спасибо>: $spasibo"
        )
    }
}