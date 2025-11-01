package artifact

class Weapon(name: String,
    power: Int,
    rarity: String,
    val damageType: String = "Обычный",
    val isTwoHanded: Boolean = false
) : MagicItem(name, power, rarity) {
    override fun describe() {
        println("Название: $name, сила: $power, редкость: $rarity, тип урона: $damageType, требуется две руки: ${if (isTwoHanded) "ДА" else "НЕТ"}")
    }

    override fun use(): String {
        return "Наносит $damageType урон силой $power"
    }
}