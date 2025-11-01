package artifact

class Relic(name: String,
            power: Int,
            rarity: String,
            val origin: String = "Обычное",
            var charges: Int = 1) : MagicItem(name, power, rarity) {
    override fun describe() {
        println("Название: $name, сила: $power, редкость: $rarity, происхождение: $origin")
    }

    override fun use(): String {
        if (charges > 0) {
            charges--
            return "Осталось $charges заряда после активации"
        } else {
            return "Количество зарядов реликвии $name закончилось"
        }
    }
}