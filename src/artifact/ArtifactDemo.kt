package artifact

fun main() {
    val sword = Weapon("Вилка", 50, "Epic", "Огонь", isTwoHanded = false)
    val healPotion = Potion("Фласка", 30, "Common", effectDuration = 10, isConsumable = true)
    val relic = Relic("Кольцо за 666 долларов хаыххы", 100, "Rare", origin = "Демоническое", charges = 2)

    val items: List<MagicItem> = listOf(sword, healPotion, relic)

    for (item in items) {
        item.describe()
        println(item.use())
    }

}