package characters

open class Enemy(
    name: String,
    hp: Int = 0,
    element: String = "Неизвестный"
) : GameCharacter(name, hp, element) {

    fun takeDamage(amount: Int) {
        println("Герою $name нанесен урон: $amount")
        hp-=amount
        if (hp <=0) {
            hp = 0
        }
        println("Здоровья осталось: $hp")
    }
    fun isStrong(): Boolean {
        return hp > 100
    }
    fun getThreatLevel(): String {
        if (hp < 0) {
            return "Некорректное значение"
        }
        return when {
            hp<=50 -> "Низкий"
            hp >=150 -> "Средний"
            else -> "Сложный"
        }
    }
    fun calculatePower(aggresionLevel: Int = 2): Int {
        return hp * aggresionLevel
    }
}