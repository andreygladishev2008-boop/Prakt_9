class Stats(
    val group: String,
    val sport: String
) {
    fun hasSport(): Boolean {
        return sport.isNotBlank() &&
                sport.lowercase() != "не указан" &&
                sport.lowercase() != "нет" &&
                sport.lowercase() != "-"
    }
    fun getSportStatus(): String {
        return if (hasSport()) {
            "$sport"
        } else {
            "Спортом не занимается"
        }
    }
    fun isSameGroup(otherGroup: String): Boolean {
        return group == otherGroup
    }
    override fun toString(): String {
        return "Группа: $group, Вид спорта: $sport"
    }
}