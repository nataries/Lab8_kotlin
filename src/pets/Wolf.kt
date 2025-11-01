package pets

class Wolf(name: String): Pet(name = name, speed = 100, maxHealth = 250) {
    val packSize: Int = 0
    override fun describe() {
        println("Имя: $name, здоровье: $maxHealth, скорость: $speed, размер стаи: $packSize")
    }
    override fun makeSound() {
        println("$name воет")
    }

}