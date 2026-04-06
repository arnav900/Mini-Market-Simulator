import kotlin.system.exitProcess

val items = mutableListOf<MarketItem>()
val defaultItem1 = MarketItem(1, "Carrot", 15.0)
val defaultItem2 = MarketItem(2, "Ginger", 12.0)
var currentDay = 0
val defaultPlayer = Player(1, "arnav2928", "Arnav")

fun showPlayerStats() {
    defaultPlayer.showStats()
}

fun showMarketStats() {
    items.forEach { it.showStats() }
}

fun buyInterface() {
    println("What product do you want to buy? ")
    items.forEach { println("[${it.id}] ${it.name}") }
    val itemNumber = readln()
    val filteredItemIndex = itemNumber.toIntOrNull()
    if (filteredItemIndex !== null) {
        println("How much? ")
        val quantity = readln()
        val filteredQuantity = quantity.toIntOrNull()
        if (filteredQuantity !== null) {
            defaultPlayer.buyItem(items[filteredItemIndex - 1], filteredQuantity)
        }
        else {
            println("Try again")
        }
    }
}

fun sellInterface() {
    println("What product do you want to sell? ")
    defaultPlayer.inventory.forEach { println("[${it.key.id}] ${it.key.name} - Quantity: ${it.value}") }
    val itemNumber = readln()
    val filteredItemIndex = itemNumber.toIntOrNull()
    if (filteredItemIndex !== null) {
        println("How much? ")
        val quantity = readln()
        val filteredQuantity = quantity.toIntOrNull()
        if (filteredQuantity !== null) {
            defaultPlayer.sellItem(items[filteredItemIndex - 1], filteredQuantity)
        }
        else {
            println("Try again")
        }
    }
}

fun main() {
    while (true) {
        showMarketStats()
        showPlayerStats()
        print("[1] Buy\n[2] Sell\n[3] Wait\n[4] Quit\n")
        val input = readln()
        val filteredInput = input.toIntOrNull()
        when (filteredInput) {
            null -> {
                println("Try again")
                continue
            }
            1 -> buyInterface()
            2 -> sellInterface()
            3 -> {
                currentDay += 1
                items.forEach { it.changePriceForNextDay() }
            }
            4 -> exitProcess(0)
                else -> println("Try again")
        }
    }
}