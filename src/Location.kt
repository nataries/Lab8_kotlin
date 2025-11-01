class Location (val name: String = "Неизвестно",
                val dangerLevel: String = "Не указано",
                val requiredLevel: Int = 0){
    fun isDangerous(): Boolean {
        return dangerLevel == "Высокий"
    }
}