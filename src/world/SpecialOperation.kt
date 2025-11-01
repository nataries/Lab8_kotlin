package world

class SpecialOperation (title: String, reward: Int, val requiresClearance: Int, val isCovert: Boolean) : Mission(title, reward) {
    fun showReward() {
        println("Требуемый уровень допуска: $requiresClearance")
        println("Режим секретности: ${if (isCovert) "Совершенно секретно" else "Обычный"}")
    }


    override fun describe() {
        println("Спецоперация '$title'. Уровень допуска: $requiresClearance, режим: ${if(isCovert) "СРОЧНО" else "Обычный"}, награда: $reward золотых\n")
    }
}