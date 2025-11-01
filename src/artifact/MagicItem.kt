package artifact

open class MagicItem(
    val name: String,
    val power: Int,
    val rarity: String
) {
    open fun describe() {
        println("Название: $name, сила: $power, редкость: $rarity")
    }
    open fun use(): String {
        return "Предмет $name использован"
    }
}