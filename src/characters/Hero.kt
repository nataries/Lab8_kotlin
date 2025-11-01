package characters

import magic.Spell
import world.Quest

class Hero(
    name: String,
    var gender: String = "Неизвестен",
    val role: String = "Неизвестен",
    hp: Int = 0,
    var mp: Int = 0,
    val level: Int = 0,
    element: String = "Неизвестный",
    val experience: Int = 0
) : GameCharacter(name, hp, element) {

    fun isAlive(): Boolean {
        return hp > 0
    }
    fun sayHello() {
        println("Моё имя - $name, и моё путешествие только начинается!")
    }

    fun showStatus() {
        ("Name: ${name}\nGender: ${gender}\nClass: ${role}\nЗдоровье: ${hp}\nМана: ${mp}\nElement: ${element}\nLevel: ${level}")
    }

    fun meditate() {
        println("$name медитирует")
        mp+=20
        println("$name восстановил ману. Её количество: $mp")
    }

    fun takeDamage(amount: Int) {
        println("$name получает урон!")
        hp-=amount
        if(hp < 0) die()
        println("Здоровья осталось: $hp")
        return
    }

    fun castSpell() {
        if (mp <= 0) {
            println("Недостаточно маны, у вас только $mp")
        } else {
            mp-=10
            println("Герой применяет магию. Осталось: $mp")
        }
    }

    fun heal() {
        if(mp <10) {
            println("Недостаточно маны, у вас только $mp")
            return
        } else {
            mp-=10
            hp+=10
            println("Лечусь! Состояние здоровья $hp, потрачено 10 маны ")
            println("Здоровье: $hp | Мана: $mp")
        }
    }

    fun greet(name: String) {
        println("Hello $name")
    }

    fun die() {
        println("Герой $name умер")
    }

    fun attack(enemy: Enemy, damage: Int) {
        println("$name атакует врага ${enemy.name}")
        enemy.takeDamage(damage)
    }

    fun castSpellOn(enemy: Enemy, spellName: String, damage: Int) {
        println("$name использует заклинание $spellName против ${enemy.name}")
        if (element == enemy.element) {
            println("Стихии совпадают, урон снижен")
            val reducedDamage = damage / 2
            enemy.takeDamage(reducedDamage)
        } else {
            enemy.takeDamage(damage)
        }
        mp-=10
        if (mp < 0) mp= 0
        println("Осталось маны: $mp")
    }

    fun duel(opponent: Hero) {
        println("Дуэль между $name и ${opponent.name} начинается!")
        println("$name атакует первым!")
        opponent.takeDamage(15)

        println("${opponent.name} отвечает")
        this.takeDamage(15)
        println("Дуэль завершена")
        println("Состояние героев: ")
        this.showStatus()
        opponent.showStatus()
    }
    fun canAcceptQuest(quest: Quest): Boolean {
        val canAccept = when (quest.difficulty.lowercase()) {
            "лёгкий" -> level >=1
            "средний" -> level >=3
            "сложный" -> level >=5
            else -> false
        }
        if (canAccept) {
            println("$name может принять квест ${quest.title}")
        } else {
            println("$name не может принять квест ${quest.title}. Требуется более высокий уровень")
        }
        return canAccept
    }
    fun canCast(spell: Spell): Boolean {
        return ((spell.name.length <= level * 2) && (spell.width <= 5) && (spell.height <=5))
    }
}