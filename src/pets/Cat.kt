package pets

class Cat(name: String): Pet(name = name, speed = 80, maxHealth = 150) {
    val stealthLevel: Int = 0

    override fun describe() {
        println("Имя питомца: $name, здоровье: $maxHealth, скорость: $speed\nНаш $name очень скрытный!")
    }
    override fun makeSound() {
        println("$name мяукает")
    }

}