package magic

fun main() {
    val fireBall = Spell("Огненный шар", width = 3, 3, "\uD83D\uDD25")
    println("Заклинание: ${fireBall.name}\nСимвол: ${fireBall.symbol}\nДлится: ${fireBall.duration}\n")
    val heal = InstantSpell("Лечение", "\uD83D\uDC9A", 15, 200)
    println("Мгновенное заклинание: ${heal.name}\nСимвол: ${heal.symbol}\nДлится: ${heal.duration}\nСила: ${heal.power}")

//    val fireWall = Spell("Огненная стена", 5, 3, "\uD83D\uDD25")
//    fireWall.cast()
//
//    val iceSheet = Spell("Ледяной щит", 4, "\u2744\uFE0F")
//    iceSheet.cast()
//    val spell = Spell()
//    spell.cast()
//
//    println(fireWall.area())
//    println(iceSheet.area())
//    println(spell.area())
}