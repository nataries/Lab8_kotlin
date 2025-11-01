package world

open class Mission (
    val title: String,
    val reward: Int?
) {
    open fun describe() {
        println("Название: $title, награда: $reward")
    }
    open fun isHighReward(): Boolean {
        return (reward !!> 1000)
    }
}