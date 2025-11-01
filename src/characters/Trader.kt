package characters
import world.Quest
import world.QuestType

class Trader(
    val name: String,
    private val quests: MutableList<Quest> = mutableListOf())
{
    fun showAvailableQuests() {
        println("Доступные квесты от $name")
        quests.forEachIndexed { index, quest ->
            println("${index + 1}. ${quest.title} (${quest.questType.description}) - Награда: ${quest.reward} золота")
        }
    }
    fun giveQuest(index: Int): Quest? {
        return if (index in 1..quests.size) quests[index - 1] else null
    }
    fun addQuest(quest: Quest) {
        quests.add(quest)
        println("Квест '${quest.title}' добавлен.")
    }
    fun removeQuest(index: Int) {
        if (index in 1..quests.size) {
            val removed = quests.removeAt(index - 1)
            println("Квест '${removed.title}' удалён")
        } else {
            println("Некорректный номер")
        }
    }
    fun start() {
        while(true) {
            println("Выберите действие: ")
            println("1 - Добавить квест")
            println("2 - Показать все квесты")
            println("3 - Взять квест (удалить из списка)")
            println("0 - Выйти")
            print("Ваш выбор: ")
            val num = readln().toIntOrNull()
            when(num) {
                1 -> {
                    print("Введите название квеста: ")
                    val title = readln()
                    print("Введите длительность (часы): ")
                    val duration = readln().toIntOrNull() ?:0
                    print("Введите награду (золото): ")
                    val reward = readln().toIntOrNull() ?:0
                    print("Введите сложность (лёгкий, средний, сложный): ")
                    val difficulty = readln()
                    print("Введите тип квеста (DELIVERY, ELIMINATION, ESCORT, EXPLORE, BOSSFIGHT): ")
                    val typeOfQuest = readln().uppercase()
                    val questType = QuestType.valueOf(typeOfQuest)
                    addQuest(Quest(title, duration, reward, difficulty, questType))
                }
                2 -> {showAvailableQuests()}
                3 -> {
                    if (quests.isEmpty()) {
                        println("Нет доступных квестов")
                    } else {
                        println("Kвесты для удаления: ")
                        quests.forEachIndexed { index, quest -> println("${index + 1}. ${quest.title}") }
                    }
                    print("Введите номер для удаления квеста: ")
                    val num = readln().toIntOrNull()
                    if (num == null || num !in 1..quests.size) {
                        println("Некорректный номер квеста")
                    } else {
                        val q1 = giveQuest(num)
                        if (q1!=null) {
                            println("Вы взяли квест ${q1.title}")
                            removeQuest(num)
                        } else {
                            println("Некорректный номер")
                        }
                    }
                }
                0 -> {println("Вы вышли!")
                break}
                else -> println("Некорректный выбор")
                }
            }
        }
    }

