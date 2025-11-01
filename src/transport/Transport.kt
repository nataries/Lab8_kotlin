package transport

open class Transport(
    val name: String,
    val speed: Int,
    val capacity: Int
) {
    fun describe() {
        println("Название транспорта: $name, скорость: $speed, сколько человек можно перевезти: $capacity")
    }
    open fun move() {
        println("$name передвигается")
    }
    open fun specialAbility() {
        println("$name имеет дополнительные возможности")
    }
}