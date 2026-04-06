data class Player(val id: Int, val userName: String, val name: String) {
    var currentBalance: Double
    var inventory: MutableMap<MarketItem, Int>

    init {
        println("Welcome Player number: ${id}")
        currentBalance = 500.0
        inventory = mutableMapOf()
        items.forEach { inventory[it] = 0 }
    }

    private fun decreaseBalance(amount: Double) {
        if (amount > 0) {
            currentBalance -= amount
        }
    }

    private fun increaseBalance(amount: Double) {
        if (amount > 0) {
            currentBalance += amount
        }
    }

    private fun addItemToInventory(item: MarketItem, quantity: Int) {
        if (inventory.containsKey(item)) {
            val newQuantity = inventory[item]!!.plus(quantity)
            inventory[item] = newQuantity
        }
        else {
            inventory[item] = quantity
        }
    }

    private fun removeItemFromInventory(item: MarketItem, quantity: Int) {
        if (inventory.containsKey(item) && inventory[item]!! >= quantity) {
            val newQuantity = inventory[item]!!.minus(quantity)
            if (newQuantity >= 0) {
                inventory[item] = newQuantity
            }
        }
    }

    fun buyItem(item: MarketItem, quantity: Int) {
        if (items.contains(item) && quantity > 0) {
            decreaseBalance(item.currentPrice)
            addItemToInventory(item, quantity)
        }
    }

    fun sellItem(item: MarketItem, quantity: Int) {
        if (items.contains(item) && quantity > 0) {
            increaseBalance(item.currentPrice)
            removeItemFromInventory(item, quantity)
        }
    }

    fun showStats() {
        println("Player Name: ${name}")
        println("Current Balance: ${currentBalance}")
        println("Inventory:")
        inventory.forEach { (item, quantity) ->
            println("- ${item.name}: $quantity")
        }
    }
}