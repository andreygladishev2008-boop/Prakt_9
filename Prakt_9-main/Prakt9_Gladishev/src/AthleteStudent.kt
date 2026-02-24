class AthleteStudent : RegularStudent() {
    var sportRank: String = ""
    var yearsInSport: Int = 0
    var competitionsCount: Int = 0
    fun getAchievementLevel(): String {
        return when {
            yearsInSport > 5 && competitionsCount > 20 -> "Профессиональный уровень"
            yearsInSport > 3 && competitionsCount > 10 -> "Средний уровень"
            yearsInSport > 1 -> "Начинающий"
            else -> "Новичок"
        }
    }
    fun train() {
        println("$firstName тренируется по $sport")
    }
    fun compete() {
        println("$firstName участвует в соревнованиях! Всего соревнований: $competitionsCount")
    }
    override fun printInfo() {
        super.printInfo()
        println("СПОРТИВНЫЕ ДОСТИЖЕНИЯ:")
        println("Разряд: $sportRank")
        println("Стаж: $yearsInSport лет")
        println("Соревнований: $competitionsCount")
        println("Уровень: ${getAchievementLevel()}")
        println("---")
    }
}