fun main() {
    val sberDebitCard = SberDebitCard()
    with(sberDebitCard) {
        getInfo()
        getBalance()
        addMoney(0.0)
        addMoney(5_000.0)
        getInfo()
        getBalance()
        pay(3_000.0)
        getInfo()
        getBalance()
        pay(3_000.0)
        getInfo()
        getBalance()
        pay(0.0)
    }
}
