import java.time.LocalDate
class Student(
    firstName: String,
    middleName: String,
    lastName: String,
    gender: String,
    birthDate: LocalDate,
    val height: Double,
    val weight: Double,
    val stats: Stats
) : Person(firstName, middleName, lastName, gender, birthDate) {
    constructor(
        firstName: String,
        middleName: String,
        lastName: String,
        gender: String,
        birthDate: LocalDate,
        height: Double,
        weight: Double,
        group: String,
        sport: String
    ) : this(
        firstName, middleName, lastName, gender, birthDate,
        height, weight, Stats(group, sport)
    )
    fun isAdult(): Boolean {
        return getAge() >= 18
    }
    override fun printInfo() {
        super.printInfo()
        println("Группа: ${stats.group}")
        println("Вид спорта: ${stats.sport}")
        println("Рост: $height см")
        println("Вес: $weight кг")
        println("Совершеннолетний: ${if (isAdult()) "да" else "нет"}")
    }
}