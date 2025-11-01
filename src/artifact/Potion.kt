package artifact

class Potion(name: String,
             power: Int,
             rarity: String,
    val effectDuration: Int = 0,
    val isConsumable: Boolean = false) : MagicItem(name, power, rarity) {

    override fun describe() {
        println("Название: $name, сила: $power, редкость: $rarity. Длительность эффекта: $effectDuration секунд")
    }

    override fun use(): String {
        return if (isConsumable) {
            "Зелье выпито! Запасы закончились, ведь $name можно было воспользоваться только один раз"
        } else {
            "Зелье выпито! Вы можете обращаться к зелью, когда будете в этом нуждаться"
        }
    }
}