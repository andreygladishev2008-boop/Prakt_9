import java.time.LocalDate
fun createStudentFromInput(): Student {
    println("ВВОД ДАННЫХ СТУДЕНТА")
    print("Введите фамилию: ")
    val lastName = readlnOrNull() ?: ""
    print("Введите имя: ")
    val firstName = readlnOrNull() ?: ""
    print("Введите отчество: ")
    val middleName = readlnOrNull() ?: ""
    print("Введите пол (мужской/женский): ")
    val gender = readlnOrNull() ?: ""
    println("Введите дату рождения:")
    print("Год (например, 2004): ")
    val year = readlnOrNull()?.toIntOrNull() ?: 2000
    print("Месяц (1-12): ")
    val month = readlnOrNull()?.toIntOrNull() ?: 1
    print("День: ")
    val day = readlnOrNull()?.toIntOrNull() ?: 1
    print("Введите рост (в см): ")
    val height = readlnOrNull()?.toDoubleOrNull() ?: 170.0
    print("Введите вес (в кг): ")
    val weight = readlnOrNull()?.toDoubleOrNull() ?: 70.0
    print("Введите группу: ")
    val group = readlnOrNull() ?: ""
    print("Введите вид спорта: ")
    val sport = readlnOrNull() ?: "не указан"
    return Student(
        firstName = firstName,
        middleName = middleName,
        lastName = lastName,
        gender = gender,
        birthDate = LocalDate.of(year, month, day),
        height = height,
        weight = weight,
        group = group,
        sport = sport
    )
}
fun main() {
    print("Введите количество студентов: ")
    val count = readlnOrNull()?.toIntOrNull() ?: 3
    val students = Array(count) { index ->
        println("\nСтудент ${index + 1}")
        createStudentFromInput()
    }
    println("\nИНФОРМАЦИЯ О ВСЕХ СТУДЕНТАХ\n")
    students.forEachIndexed { index, student ->
        println("\nСТУДЕНТ ${index + 1}:")
        student.printInfo()
    }
    println("\nСТАТИСТИКА")
    val groups = students.groupBy { it.stats.group }
    println("\nРаспределение по группам:")
    groups.forEach { (group, studentsInGroup) ->
        println("Группа $group: ${studentsInGroup.size} студент(ов)")
    }
    val sportStudents = students.count { it.stats.hasSport() }
    println("\nСпортивная активность:")
    println("Занимаются спортом: $sportStudents студентов")
    println("Не занимаются спортом: ${students.size - sportStudents} студентов")
    val tallestStudent = students.maxByOrNull { it.height }
    tallestStudent?.let {
        println("\nСамый высокий студент: ${it.getFullName()} (${it.height} см)")
    }
    val lightestStudent = students.minByOrNull { it.weight }
    lightestStudent?.let {
        println("Самый легкий студент: ${it.getFullName()} (${it.weight} кг)")
    }
    println("\nДетальная информация о спортивной активности:")
    students.forEach { student ->
        println("${student.getFullName()}: ${student.stats.getSportStatus()}")
    }
}