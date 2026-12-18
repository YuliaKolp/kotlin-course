package org.lessons.org.lessons.lesson28.homeworks

import java.time.LocalDate



private val BOOMER_START: LocalDate = LocalDate.of(1946, 1, 1)
private val BOOMER_END: LocalDate = LocalDate.of(1964, 12, 31)
private val ZOOMER_START: LocalDate = LocalDate.of(1997, 1, 1)
private val ZOOMER_END: LocalDate = LocalDate.of(2012, 12, 31)

private enum class Generation(val genName:String, val start: LocalDate, val end: LocalDate){
    BOOMER("Бумер", BOOMER_START, BOOMER_END),
    ZOOMER("Зумер", ZOOMER_START, ZOOMER_END);

    fun checkGenInterval(date: LocalDate): Boolean = !date.isBefore(start) && !date.isAfter(end)

}


fun LocalDate.identifyGenerationEnum(){
    val generation = Generation.entries.find { it.checkGenInterval(this) }?.genName ?: "Не определено"
    println(generation)

}

fun LocalDate.identifyGeneration(){

    val generation = when (this) {
        in BOOMER_START..BOOMER_END -> "Бумер"
        in ZOOMER_START..ZOOMER_END -> "Зумер"
        else -> "Не определено"
    }
    println(generation)
}

fun main() {
    /*
    6. Создайте функцию identifyGeneration, которая расширяет класс LocalDate и печатает строку, определяющую, к какому
    поколению принадлежит человек родившийся в эту дату: "Бумер" для тех, кто родился с 1946 по 1964 год включительно, и
     "Зумер" для тех, кто родился с 1997 по 2012 год включительно. Если дата рождения не попадает ни в один из этих
    диапазонов, функция должна печатать "Не определено".
    Для сравнения дат используй методы isAfter(otherDate) и isBefore(otherDate) или проверку вхождения в диапазон.
    Объекты с эталонными датами вынеси в приватные поля файла с методом identifyGeneration.
     */
    val locDate = LocalDate.of(1946, 1, 1)
    println("06: input date is $locDate")
    println(locDate.identifyGeneration())
    println(locDate.identifyGenerationEnum())
}