package characters

import magic.Spell
import world.Quest
import world.QuestType

fun main() {
    val trader = Trader("Геральт")
    trader.start()

//    val trader = Trader("Ральф")
//    trader.addQuest(Quest("Собрать травы", 2, 50, "Лёгкий", QuestType.DELIVERY))
//    trader.addQuest(Quest("Убить волков", 3, 100, "Средний", QuestType.ELIMINATION))
//    trader.showAvailableQuests()
//
//    val selectedQuest = trader.giveQuest(1)
//    selectedQuest.describe()

//    val enemy: GameCharacter = Enemy("Джин")
//    val hero = Hero("Наруто")
//    val npc = NPC("Торговец")
//
//    (enemy as Enemy).takeDamage(20)
//    enemy.takeDamage(30)
//    println(enemy.name)

//    Лаба 7, шаг 2
//    val blackSmith = NPC("Кузнец Ульфрик", hasQuest = true)
//    println(blackSmith.giveQuest())
//    blackSmith.trade()
//
//    val dragon = Boss("Алдуин", 500, "Огонь", 4, true)
//    dragon.startPhase(2)
//    println(dragon.dropLoot())
//    dragon.takeDamage(150)

//   Задание 4 (лаба 6)
//    val enemy = Enemy("Зомби", 100, "Земля")
//    println(enemy.calculatePower(4))

//    val enemy1 = Enemy("Гоблин", hp = 30)
//    println(enemy1.getThreatLevel())
//    val enemy2 = Enemy("Орк", hp = 100)
//    println(enemy2.getThreatLevel())
//    val enemy3 = Enemy("Дракон", hp = -200)
//    println(enemy3.getThreatLevel())

//   Задание 3 (лаба 6)
//    val hero1 = Hero("Гарри", "Мужской", "Волшебник", 80, 40, 10, "Огонь")
//    val spelling = Spell("Вингардиум левиоса", 4, 3, "\uD83C\uDF0A ")
//    println(hero1.canCast(spelling))

    //val hero = characters.Hero("Артур", level = 4)
//    val easyQuest = world.Quest("Сбор трав", 2, 100, "Лёгкий")
//    val hardQuest = world.Quest("Охота на дракона", 10, 1000, "Сложный")
//    hero.canAcceptQuest(easyQuest)
//    hero.canAcceptQuest(hardQuest)


//    val hero1 = characters.Hero(name = "Артур", hp = 100)
//    println("Герой жив? ${hero1.isAlive()}")
//
//    val hero2 = characters.Hero("Артур", hp = 0)
//    println("Герой жив? ${hero2.isAlive()}")

//    val naruto: characters.Hero = characters.Hero()
//    naruto.name = "Наруто Узумаки"
//    naruto.hp = 350
//    naruto.mp = 120
//    naruto.role = "Хокаге"
//    naruto.gender = "Мужской"
//    println("Name: ${naruto.name}\nGender: ${naruto.gender}\nClass: ${naruto.role}\nHP: ${naruto.hp}\nMP: ${naruto.mp}")
//
//    val sasuke: characters.Hero = characters.Hero()
//    sasuke.name = "Саске Учиха"
//    sasuke.hp = 300
//    sasuke.mp = 180
//    sasuke.role = "Шиноби"
//    sasuke.gender = "Мужской"
//    println("Name: ${sasuke.name}\nGender: ${sasuke.gender}\nClass: ${sasuke.role}\nHP: ${sasuke.hp}\nMP: ${sasuke.mp}")

//    val godjo: characters.Hero = characters.Hero()
//    godjo.name = "Годжо Сатору"
//    godjo.hp = 160
//    godjo.mp = 300
//    godjo.role = "Маг проклятий"
//    godjo.gender = "Мужской"
//    println("Name: ${godjo.name}\nGender: ${godjo.gender}\nClass: ${godjo.role}\nЗдоровье: ${godjo.hp}\nМана: ${godjo.mp}")
//    godjo.sayHello()
//    godjo.meditate()
//    godjo.takeDamage()
//    godjo.showStatus()
//    godjo.heal()
//    godjo.castSpell()
//    godjo.attack()
//
//    val orochimaru = characters.Hero()
//    orochimaru.name = "Орочимару"
//    orochimaru.role = "Боец с нунчаки"
//    orochimaru.element = "Земля"
//
//    val dementor: characters.Enemy = characters.Enemy()
//    dementor.name = "Дементор"
//    dementor.hp = 150
//    dementor.takeDamage(70)
//    orochimaru.showStatus()
//    println("${orochimaru.name} увидел врага ${dementor.name}. Его здоровье -  ${dementor.hp}")
//    orochimaru.attack(dementor, 25)
//
//    orochimaru.castSpellOn(dementor, "Расенган", 30)
//    orochimaru.duel(godjo)
}