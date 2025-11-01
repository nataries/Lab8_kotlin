package transport

class Horse(name: String, speed: Int, capacity: Int): Transport(name, speed, capacity) {
    override fun move() {
        println("$name скачет по равнинам, количество пассажиров: $capacity")
    }

    override fun specialAbility() {
        println("$name может ускориться в бою")
    }
}