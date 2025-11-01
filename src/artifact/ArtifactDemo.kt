package artifact

fun main() {
    val magic = listOf<MagicItem>(
        Potion("Зелье Мандрагоры", 140, "Rare", 60, isConsumable = true),
        Relic("Меч самурая", 220, "Epic", "Японское", 7),
        Weapon("Волшебная палочка", 5, "Common", "Огонь", isTwoHanded = true)
    )
    for (el in magic) {
        el.describe()
        println(el.use())
        println()
    }
}