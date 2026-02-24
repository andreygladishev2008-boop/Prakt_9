import java.time.LocalDate
fun main() {
    print("Введите количество студентов: ")
    val count = readln().toInt()

    val students = Array(count) { index ->
        if (index < count / 2) RegularStudent() else AthleteStudent()
    }
    for (i in 0 until count) {
        println("\nВведите данные для ${i + 1}-го студента")
        if (students[i] is RegularStudent) {
            println("Тип: Обычный студент")
        } else {
            println("Тип: Студент-спортсмен")
        }
        print("Введите фамилию: ")
        students[i].lastName = readln()
        print("Введите имя: ")
        students[i].firstName = readln()
        print("Введите отчество: ")
        students[i].middleName = readln()
        print("Введите пол (мужской/женский): ")
        students[i].gender = readln()
        println("Введите дату рождения:")
        print("Год (например, 2004): ")
        val year = readln().toInt()
        print("Месяц (1-12): ")
        val month = readln().toInt()
        print("День: ")
        val day = readln().toInt()
        students[i].birthDate = LocalDate.of(year, month, day)
        print("Введите рост (в см): ")
        val h = readln().toDouble()
        if (students[i] is RegularStudent) {
            (students[i] as RegularStudent).height = h
        } else {
            (students[i] as AthleteStudent).height = h
        }
        print("Введите вес (в кг): ")
        val w = readln().toDouble()
        if (students[i] is RegularStudent) {
            (students[i] as RegularStudent).weight = w
        } else {
            (students[i] as AthleteStudent).weight = w
        }
        print("Введите группу: ")
        val g = readln()
        if (students[i] is RegularStudent) {
            (students[i] as RegularStudent).group = g
        } else {
            (students[i] as AthleteStudent).group = g
        }
        print("Введите вид спорта (или 'не указан'): ")
        val s = readln()
        if (students[i] is RegularStudent) {
            (students[i] as RegularStudent).sport = s
        } else {
            (students[i] as AthleteStudent).sport = s
        }
        if (students[i] is AthleteStudent) {
            val athlete = students[i] as AthleteStudent
            print("Введите спортивный разряд: ")
            athlete.sportRank = readln()
            print("Введите стаж в спорте (лет): ")
            athlete.yearsInSport = readln().toInt()
            print("Введите количество соревнований: ")
            athlete.competitionsCount = readln().toInt()
        }
    }
    println("\n" + "=" * 50)
    println("ИНФОРМАЦИЯ О СТУДЕНТАХ")
    println("=" * 50)
    for (i in 0 until count) {
        println("\nСтудент №${i + 1}:")
        students[i].printInfo()
        if (students[i] is RegularStudent) {
            val rs = students[i] as RegularStudent
            println("Спортивный статус: ${rs.getSportStatus()}")
            if (rs.hasSport()) {
                println("$firstName занимается спортом")
            }
        } else {
            val athlete = students[i] as AthleteStudent
            athlete.train()
            athlete.compete()
            println("Уровень: ${athlete.getAchievementLevel()}")
        }
    }
    println("\n" + "=" * 50)
    println("СТАТИСТИКА")
    println("=" * 50)
    val groups = mutableMapOf<String, MutableList<RegularStudent>>()
    var regularCount = 0
    var athleteCount = 0
    for (i in 0 until count) {
        if (students[i] is RegularStudent) {
            regularCount++
            val rs = students[i] as RegularStudent
            groups.getOrPut(rs.group) { mutableListOf() }.add(rs)
        }
        if (students[i] is AthleteStudent) {
            athleteCount++
        }
    }
    println("\nРаспределение по группам:")
    groups.forEach { (group, studentsInGroup) ->
        println("Группа $group: ${studentsInGroup.size} студент(ов)")
    }
    var sportStudents = 0
    for (i in 0 until count) {
        if (students[i] is RegularStudent) {
            val rs = students[i] as RegularStudent
            if (rs.hasSport()) sportStudents++
        }
    }
    println("\nСпортивная активность:")
    println("Занимаются спортом: $sportStudents студентов")
    println("Не занимаются спортом: ${regularCount - sportStudents} студентов")
    println("Студентов-спортсменов (с разрядами): $athleteCount")
    var tallestStudent: Person? = null
    var maxHeight = 0.0
    for (i in 0 until count) {
        val currentHeight = if (students[i] is RegularStudent) {
            (students[i] as RegularStudent).height
        } else {
            (students[i] as AthleteStudent).height
        }
        if (currentHeight > maxHeight) {
            maxHeight = currentHeight
            tallestStudent = students[i]
        }
    }
    tallestStudent?.let {
        println("\nСамый высокий студент: ${it.getFullName()} ($maxHeight см)")
    }
    var lightestStudent: Person? = null
    var minWeight = Double.MAX_VALUE
    for (i in 0 until count) {
        val currentWeight = if (students[i] is RegularStudent) {
            (students[i] as RegularStudent).weight
        } else {
            (students[i] as AthleteStudent).weight
        }
        if (currentWeight < minWeight) {
            minWeight = currentWeight
            lightestStudent = students[i]
        }
    }
    lightestStudent?.let {
        println("Самый легкий студент: ${it.getFullName()} ($minWeight кг)")
    }
    println("\n" + "=" * 50)
    println("ДЕТАЛЬНАЯ ИНФОРМАЦИЯ О СПОРТИВНОЙ АКТИВНОСТИ")
    println("=" * 50)
    for (i in 0 until count) {
        if (students[i] is RegularStudent) {
            val rs = students[i] as RegularStudent
            println("${rs.getFullName()}: ${rs.getSportStatus()}")
        }
    }
}