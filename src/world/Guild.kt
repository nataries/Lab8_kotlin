package world

fun main() {
    val deliveryQuest = Quest("Доставка груза", 7, 300, "Средний", QuestType.DELIVERY)
    val eliminationQuest = Quest("Устранение зомби", 2, 100, "Лёгкий", QuestType.ELIMINATION)
    val escortQuest = Quest("Сопровождение торговца", 4, 120, "Лёгкий", QuestType.ESCORT)
    val exploreQuest = Quest("Поездка в Чёрные земли", 12, 550, "Сложный", QuestType.EXPLORE)
    val bossfightQuest = Quest("Битва с Герцогом", 1, 470, "Средний", QuestType.BOSSFIGHT)
    val quests = listOf<Quest>(deliveryQuest, eliminationQuest, escortQuest, exploreQuest, bossfightQuest)
    for (quest in quests) {
        quest.printInfo()
        quest.describe()
        println()
    }
    escortQuest.printInfo()
    printExplore(quests)

//    val missions = listOf<Mission>(
//    Quest("Охота на монстра", 5, 600, "Средний"),
//        SpecialOperation("Ночной рейд", 1500, 2,isCovert = true ),
//        Contract("Сопровождение каравана", "Гильдия Торговцев", "Доставить груз через лес", 800, isUrgent = true))
//for (mis in missions) {
//    mis.describe()
//    println("Высокая награда: ${if (mis.isHighReward()) "ДА" else "НЕТ"}")
//    println()
//}
//    val quest = Quest("Поиск артефакта", 3, 800, "Средний")
//    println("Информация о квесте: ")
//    println("Название: ${quest.title}, Награда: ${quest.reward}")
//    val contract = Contract("Защита каравана", "Гильдия купцов", "Сопровождение", 1500)
//    println("\nИнформация о контракте: ")
//    println("Название: ${contract.title}, Заказчик: ${contract.clientName}")
//    val specOp = SpecialOperation("Операция Тень", 5000, 2, isCovert = true)
//    println("\nИнформация о спецоперации")
//    println("Название: ${specOp.title}")
//    specOp.showReward()

//    val quest1 = world.Quest("Охота", 2, 300, "Средний")
//    println(quest1.goldPerHour())
//    val quest2 = world.Quest("Рыбалка", 0, 500, "Лёгкий")
//    println(quest2.goldPerHour())

    //val quest = world.Quest("Охота на гоблинов", 3, 3000, "Лёгкий" )
//    val quest = world.Quest("Побег из замка", 5, 700, "Сложный")
//    println("Квест сложный? ${quest.isHard()}")

//    print("Введите название квеста: ")
//    val title = readln()
//    print("Введите время выполнения (в часах): ")
//    val duration = readln().toInt()
//    print("Введите награду в монетах: ")
//    val reward = readln().toInt()
//    print("Введите уровень сложности: ")
//    val difficulty = readln()

//   quest.init(title, duration, reward, difficulty)
//    quest.printInfo()
//    quest.init(title = "Охота на тролля", duration = 7, reward = 500, difficulty = "Hard")
//    quest.printInfo()
//
//    val quests = mutableListOf<world.Quest>()
//    for (i in 1..3) {
//        println("Добавим квест #$i")
//        val q = world.Quest()
//        print("Название: ")
//        val title = readln()
//        print("Время (ч): ")
//        val duration = readln().toInt()
//        print("Награда: ")
//        val reward = readln().toInt()
//        print("Сложность: ")
//        val difficulty = readln()
//    }
}

fun printExplore(quests: List<Quest>) {
    for (quest in quests) {
        if (quest.questType == QuestType.EXPLORE) {
            println("Квест типа EXPLORE")
            quest.printInfo()
        }
    }
}