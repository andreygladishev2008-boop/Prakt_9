class RegularStudent : Person() {
    var group: String = ""
    var sport: String = ""
    var height: Double = 0.0
    var weight: Double = 0.0
    fun hasSport(): Boolean {
        return sport.isNotBlank() &&
                sport.lowercase() != "не указан" &&
                sport.lowercase() != "нет" &&
                sport.lowercase() != "-"
    }
    fun getSportStatus(): String {
        return if (hasSport()) {
            sport
        } else {
            "Спортом не занимается"
        }
    }
    fun isAdult(): Boolean {
        return getAge() >= 18
    }
    override fun printInfo() {
        super.printInfo()
        println("Группа: $group")
        println("Вид спорта: $sport")
        println("Рост: $height см")
        println("Вес: $weight кг")
        println("Совершеннолетний: ${if (isAdult()) "да" else "нет"}")
        println("---")
    }
}