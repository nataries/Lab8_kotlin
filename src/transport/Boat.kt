package transport

class Boat(
    name: String,
    speed: Int,
    capacity: Int,
) : Transport(name, speed, capacity) {
    override fun move() {
        println("$name плывёт по воде, количество пассажиров: $capacity")
    }
    override fun specialAbility() {
        println("$name может перевозить группу по рекам и озёрам")
    }
}