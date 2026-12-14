package org.lessons.org.lessons.lesson27.homeworks

/*
Задание 1.1 Создай Enum со статусами прохождения теста (passed, broken, failed).
 */
enum class TestRes{
    PASSED,
    BROKEN,
    FAILED
}

/*
Задание 1.2 Создай Enum с типами жилой недвижимости для сайта аренды, включая человекопонятные названия этих типов.
*/
enum class RealEstateType(val displayName: String) {
    APARTMENT("Квартира"),
    ROOM("Комната"),
    HOUSE("Частный дом"),
    TOWNHOUSE("Таунхаус"),
    STUDIO("Студия")
}

/*
Задание 1.3 Создай Enum с планетами солнечной системы, включая расстояние до солнца в астрономических единицах и вес планеты.
 */
enum class SolarSysPlanets(val distToSun: Double, val weight: Double) {
    MERCURY(0.39, 3.30e23),
    VENUS(0.72, 4.87e24),
    EARTH(1.0, 5.97e24),
    MARS(1.52, 6.42e23),
    JUPITER(5.20, 1.90e27),
    SATURN(9.58, 5.68e26),
    URANUS(19.22, 8.68e25),
    NEPTUNE(30.05, 1.02e26)
}

/*
Задание 2
Создай функцию, которая выводит на печать человекочитаемые названия типов недвижимости в порядке возрастания длины названия enum.
 */
fun getRealstateNamesSorted(){
    RealEstateType.entries
        //.sortedBy { it.name.length }
        .sortedBy { it.displayName.length }
        .forEach { println(it.displayName) }

}

/*
// Перечисление для выбора поля сортировки
enum class SortField {
    NAME,
    DISPLAY_NAME
}

fun printSortedPropertyTypes(nameToSortBy: SortField) {
    PropertyType.entries
        .sortedBy { property ->
            when (nameToSortBy) {
                SortField.NAME -> property.name.length
                SortField.DISPLAY_NAME -> property.displayName.length
            }
        }
        .forEach { println(it.displayName) }
}
fun main() {
    println("--- Сортировка по системному name ---")
    printSortedPropertyTypes(SortField.NAME)

    println("\n--- Сортировка по displayName ---")
    printSortedPropertyTypes(SortField.DISPLAY_NAME)
}
 */

/*
Задание 3
Создай функцию, которая принимает лямбду без аргументов и возвращаемого значения и возвращает Enum со статусом
прохождения теста в зависимости от того как выполнится принятая лямбда:
если без исключений - PASSED
если будет AssertionError - FAILED
прочие исключения  - BROKEN
 */
fun getTestStatus(fnc: () -> Unit): TestRes {
    return try {
        fnc()
        TestRes.PASSED
    } catch (e: AssertionError) {
        TestRes.FAILED
    } catch (e: Throwable) {
        TestRes.BROKEN
    }
}

/*
Задание 4
Создай функцию, которая принимает лямбду и возвращает enum планеты. Лямбда должна принимать планету и возвращать булево
значение. Лямбда здесь выступает в качестве фильтра, который должен отфильтровать список всех планет по какому-либо
признаку (расстояние или вес). Вернуть нужно первый элемент из отфильтрованного списка или выкинуть исключение если
список пустой.
 */
fun getPlanetType(fnc: (SolarSysPlanets) -> Boolean): SolarSysPlanets {
    return SolarSysPlanets.entries
        .firstOrNull(fnc)
        ?: throw RuntimeException("Подходящей планеты не найдено")
}
fun main() {
    val planet = SolarSysPlanets.EARTH
    //println("Расстояние: ${planet.distToSun} а.е., масса: ${planet.weight} кг")
    //getRealstateNamesSorted()
}

