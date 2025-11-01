package world

class Quest(title: String, val duration: Int, reward: Int, val difficulty: String, val questType: QuestType) : Mission(title, reward)
{

    //    fun init(title: String, duration: Int, reward: Int, difficulty: String) {
//        this.title = title
//        this.duration = duration
//        this.reward = reward
//        this.difficulty = difficulty
//    }

    fun printInfo() {
        println("Название квеста: ${this.title}, время выполнения: ${this.duration}, награда: ${this.reward}, уровень сложности: ${this.difficulty}")
        println("Тип квеста: ${questType.description}")

    }
//    fun getReward(): Int {
//        return 500
//    }
    //fun getDifficulty(): String = "Лёгкий"

    override fun describe() {
        println("Квест '$title' на $duration часов, сложность: $difficulty, награда: $reward золотых")
        println("Тип квеста: ${questType.description}")
    }
    fun goldPerHour(): Int {
        require(duration >=0 && reward!! >=0) { "Длительность и награда не могут быть отрицательными!" }
        if (duration == 0) return 0
        return reward / duration
    }
    fun isHard(): Boolean {
        return difficulty.lowercase() == "сложный"
    }


}