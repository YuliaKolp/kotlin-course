package org.lessons.org.lessons.lesson28.homeworks


import java.time.*
import java.time.format.DateTimeFormatter
import java.time.temporal.Temporal


fun printTemporalFormat04(date: Temporal) {
    val formatter = when (date) {
        is ZonedDateTime -> DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS ZZZ")
        is LocalDateTime -> DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS")
        is LocalTime -> DateTimeFormatter.ofPattern("HH:mm:ss.SSS")
        is LocalDate -> DateTimeFormatter.ofPattern("yyyy-MM-dd")
        is OffsetTime -> DateTimeFormatter.ofPattern("HH:mm:ss.SSS ZZZ")
        is OffsetDateTime -> DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS ZZZ")
        is Instant -> DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS ZZZ")
            .withZone(ZoneId.systemDefault())
        else -> throw IllegalArgumentException("Неподдерживаемый тип: ${date::class.simpleName}")
    }
    println("04: форматированное значение ${formatter.format(date)}")
}

fun printTemporalISOFormat04(date: Temporal) {
    val formatter = when (date) {
        is ZonedDateTime -> DateTimeFormatter.ISO_ZONED_DATE_TIME
        is OffsetDateTime -> DateTimeFormatter.ISO_OFFSET_DATE_TIME
        is LocalDateTime -> DateTimeFormatter.ISO_LOCAL_DATE_TIME
        is LocalDate -> DateTimeFormatter.ISO_LOCAL_DATE
        is OffsetTime -> DateTimeFormatter.ISO_OFFSET_TIME
        is LocalTime -> DateTimeFormatter.ISO_LOCAL_TIME
        is Instant -> DateTimeFormatter.ISO_INSTANT
        else -> throw IllegalArgumentException("Неподдерживаемый тип: ${date::class.simpleName}")
    }
    println("04: форматированное ISO значение ${formatter.format(date)}")
}

fun checkLeapYear(inDate: LocalDate) {
    if (inDate.isLeapYear) {
        println("${inDate.year} високсоный!")
    } else {
        println("${inDate.year} не високсоный!")
    }
}

fun main() {
    // 1. Создай текущую метку времени и выведи её на печать (чтобы ещё раз запомнить название этого класса)
    val curentTime01 = Instant.now()
    println("01: текущая метка времени $curentTime01")

    //2. Создай дату своего дня рождения.
    val ykBirthDate = LocalDate.of(1986, 8, 12)

    //3. Создай период между датой своего рождения и текущей датой. Выведи на печать количество лет из этого периода.
    val dif03 = Period.between(ykBirthDate, LocalDate.now())
    println("03: период между датой рождения и текущей датой ${dif03.years}")

    /*
    4.	Создай функцию, которая принимает тип Temporal и выводит форматированное значение в зависимости от того,
    содержит ли аргумент время и часовой пояс. Temporal - это общий тип для разных классов даты-времени. В
    форматированном значении нужно выводить часы, минуты, секунды и таймзону, если они представлены в переданном
    объекте. Обработай в методе все типы дат, которые знаешь. Реализуй два варианта функции - с собственный
    форматированием и с форматами из ISO коллекции.
     */
    //val curentTimeTZ01 = curentTime01.atZone(ZoneId.systemDefault())
    val dateTimeTypeSamples04: List<Temporal> = listOf(
        curentTime01,                                   // Instant
        ykBirthDate,                                    // LocalDate
        LocalTime.now(),                                // LocalTime
        LocalDateTime.now(),                            // LocalDateTime
        curentTime01.atZone(ZoneId.systemDefault()),    // ZonedDateTime
        OffsetDateTime.now(),                           // OffsetDateTime
        OffsetTime.now()                                // OffsetTime
    )

    for (entry in dateTimeTypeSamples04){
        println("04: тип переменной  ${entry::class.simpleName}, значение '$entry'")
        printTemporalFormat04(entry)
        printTemporalISOFormat04(entry)
    }

    //5. Создай объекты дат и/или времени которые мы изучили и по очереди передай их в метод созданный выше. Не используй в них метод now()

    val dateTimeTypeSamples05: List<Temporal> = listOf(
        LocalTime.of(15, 30, 45),
        LocalDate.of(2026, 8, 12)
    )
    for (entry in dateTimeTypeSamples04){
        println("05: тип переменной  ${entry::class.simpleName}, значение '$entry'")
        printTemporalFormat04(entry)
        printTemporalISOFormat04(entry)
    }

    /*
    7.	Создай два объекта даты: 25 февраля 2023 года и 25 февраля 2024 года. Создай форматтер, который форматирует дату
    в месяц и день.
     */
    val date2023 = LocalDate.of(2023, 2, 25)
    val date2024 = LocalDate.of(2024, 2, 25)
    val monthDayFormatter = DateTimeFormatter.ofPattern("MM-dd")

    // 8. Выведи первую отформатированную дату, прибавив к ней 10 дней.
    val days2023pl10 = date2023.plusDays(10)
    println("08: ('$date2023' + 10 дней): ${days2023pl10.format(monthDayFormatter)}") // Выведет: 03-07

    // 9. Выведи вторую отформатированную дату, прибавив к ней 10 дней. Найди отличия)))
    val days2024pl10 = date2024.plusDays(10)
    println("09: ('$date2024' + 10 дней): ${days2024pl10.format(monthDayFormatter)}")

    checkLeapYear(date2023)
    checkLeapYear(date2024)

}