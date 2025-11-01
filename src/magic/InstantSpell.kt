package magic

class InstantSpell(name: String,
                   symbol: String,
                   duration: Int,
                   val power: Int = 0) : MagicEffect(name, symbol, duration = 0) {
}