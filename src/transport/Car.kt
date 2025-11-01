package transport

class Car(name: String, speed: Int, capacity: Int) : Transport(name, speed, capacity) {
    override fun move() {
        println("$name передвигается по наземным дорогам, количество пассажиров: $capacity")
    }

    override fun specialAbility() {
        println("$name умеет совершать рискованные манёвры")
    }
}