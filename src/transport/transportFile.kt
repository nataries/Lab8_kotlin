package transport

fun main() {
    val transports = listOf<Transport>(
        Boat("Летучий голландец", 120, 18),
        Car("NIVA", 90, 5),
        Dragon("Клювокрыл", 100, 3),
        Horse("Гнедой", 40, 2)
    )
    for (t in transports) {
        t.describe()
        t.move()
        t.specialAbility()
        println()
    }
}