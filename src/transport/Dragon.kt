package transport

class Dragon(
    name: String,
    speed: Int,
    capacity: Int
) : Transport(name, speed, capacity) {
    override fun move() {
        println("$name летит высоко над землёй, количество пассажиров: $capacity")
    }

    override fun specialAbility() {
        println("$name дышит огнём и перевозит героя по воздуху")
    }
}