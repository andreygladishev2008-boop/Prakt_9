import java.time.LocalDate
import java.time.Period
import java.time.format.DateTimeFormatter
open class Person {
    open var firstName: String = ""
    open var middleName: String = ""
    open var lastName: String = ""
    open var gender: String = ""
    open var birthDate: LocalDate = LocalDate.now()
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