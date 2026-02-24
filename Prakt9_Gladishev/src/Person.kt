import java.time.LocalDate
import java.time.Period
import java.time.format.DateTimeFormatter
open class Person(
    val firstName: String,
    val middleName: String,
    val lastName: String,
    val gender: String,
    val birthDate: LocalDate
) {
    fun getAge(): Int {
        return Period.between(birthDate, LocalDate.now()).years
    }
    fun getFullName(): String {
        return "$lastName $firstName $middleName"
    }
    fun getFormattedBirthDate(): String {
        val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")
        return birthDate.format(formatter)
    }
    open fun printInfo() {
        println("ФИО: ${getFullName()}")
        println("Пол: $gender")
        println("Дата рождения: ${getFormattedBirthDate()}")
        println("Возраст: ${getAge()} лет")
    }
}