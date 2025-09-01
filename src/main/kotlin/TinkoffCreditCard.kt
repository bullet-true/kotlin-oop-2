class TinkoffCreditCard(creditLimitArg: Double): CreditCard(creditLimitArg) {
    private var accumulation = 0.0 // накопление в размере 0.005% от суммы пополнений

    override fun addMoney(money: Double) {
        super.addMoney(money)
        if (isAdded) {
            accumulation += money * 0.00005
        }
    }

    override fun getInfo() {
        println(
            "INFO. Баланс кредитной карты: $balance. " +
            "Из них кредитные средства: $creditBalance, собственные средства: $ownBalance. " +
            "Кредитный лимит по карте: $creditLimit. " +
            "\nНакоплено от суммы пополнений: $accumulation"
        )
    }
}