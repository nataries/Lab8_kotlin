package pets

class Eagle(name: String) : Pet(name = name, speed = 250, maxHealth = 50) {
    val flightHeight: Int = 0
    override fun describe() {
        println("Имя питомца: $name, здоровье: $maxHealth, скорость: $speed\nОт зоркого взгляда ${name} ничего не скроется")
    }

    override fun makeSound() {
        println("$name кричит")
    }
}