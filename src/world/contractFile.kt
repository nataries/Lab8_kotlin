package world

fun main() {
    val client1 = Contract("VKontacte", "Pavel Durov", "Creation of App", 1000)
    client1.printContractInfo()
    println(client1.isHighReward())
}