import kotlin.random.Random

data class MarketItem(val id: Int, val name: String, var basePrice: Double) {
    var currentPrice: Double
    var _day: Int

    init {
        if (basePrice <= 0) basePrice = 10.0
        items.add(this)
        currentPrice = basePrice
        _day = currentDay
    }

    private fun changeCurrentPrice() {
        if (detectDayChange()) {
            val randomDeltaChange = Random.nextDouble(-2.0, 2.0)
            currentPrice += randomDeltaChange
        }
    }

    private fun detectDayChange(): Boolean {
        return (currentDay - _day) > 0
    }

    fun changePriceForNextDay() {
        changeCurrentPrice()
    }

    fun showStats() {
        println("Item Name: ${name}")
        println("Current Price: ${currentPrice}")
    }
}