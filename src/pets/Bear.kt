package pets

class Bear(name: String) : Pet(name = name, speed = 50, maxHealth = 550) {
    val strength: Int = 0
    override fun describe() {
        println("Имя питомца: $name, здоровье: $maxHealth, скорость: $speed\nУ $name силушка богатырская - 350")
    }

    override fun makeSound() {
        println("$name рычит")
    }
}