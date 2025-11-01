package pets

open class Pet (
    val name: String,
    val maxHealth: Int,
    val speed: Int
) {

    open fun describe() {
        println("Имя питомца: $name, здоровье: $maxHealth, скорость: $speed")

    }
    open fun makeSound() {
        println("$name подаёт голос")
    }
}