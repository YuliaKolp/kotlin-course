package org.lessons.org.lessons.lesson24.homeworks

/*
1. Создай функцию, которая:
принимает булево значение
принимает функцию, принимающую строку и ничего не возвращающую
возвращает целое число
 */

fun highOrderFun01(arg: Boolean, simpleFun01: (String) -> Unit): Int {
    return 1
}

/*
2. Создай функцию расширения целого числа, которая:
принимает функцию расширения целого числа, принимающую строку и возвращающую список строк
возвращает список строк
 */
fun Int.simpleFun02(arg:String): List<String> {
    return listOf(arg)
}
fun Int.highOrderFun02(simpleFun02: Int.(String) -> List<String>): List<String> {
    val list01 = this.simpleFun02("some string 01")
    val list02 = listOf("some string 02")
    return ((list01 + list02).distinct())
}

/*
3. Создай функцию с двумя дженериками расширяющую первый дженерик, которая:
принимает функцию расширяющую первый дженерик, ничего не принимает и возвращает второй дженерик
возвращает второй дженерик
 */
fun <F, S> F.highOrderFun03(simpleFun03: F.() -> S): S {
    return simpleFun03()
}


/*
4. Создай функцию, которая:
1. принимает строку
2. возвращает функцию, которая ничего не принимает и возвращает строку
 */

fun simpleFun04(): String {
    return "Simple Fun 04"
}
fun highOrderFun04(arg: String): () -> String {
    return ::simpleFun04
}

//fun ex4(arg: String): () -> String {
//    val fnc: () -> String = { arg }
//    return fnc
//}

/*
5. Создай функцию расширяющую дженерик, которая:
1. ничего не принимает
2. возвращает функцию, принимающую строку и возвращающую дженерик
 */
fun <G> G.highOrderFun05(): (String) -> G {
    val fn: (String) -> G = {this}
    return fn
}


/*
Задание 6.

Скопируй набор кодов цвета и функцию окрашивания строки в переданный в неё цвет из набора.

object Colors {
   const val RESET = "\u001B[0m"
   const val RED = "\u001B[31m"
   const val GREEN = "\u001B[32m"
   const val YELLOW = "\u001B[33m"
   const val BLUE = "\u001B[34m"
   const val PURPLE = "\u001B[35m"
   const val CYAN = "\u001B[36m"
   const val WHITE = "\u001B[37m"
}

fun String.colorize(color: String): String {
   return "$color$this${Colors.RESET}"
}
Напиши функцию colorizeWords которая печатает слова из длинного предложения разбитого по пробелу разным цветом. Правило подбора цвета для каждого слова нужно передавать в виде функции, которая принимает слово и возвращает это же слово но уже "в цвете" через функцию colorize.

Функция colorizeWords должна расширять строку и эту же строку и обрабатывать.

Напиши несколько функций обработки слов:

цвет слова зависит от его характеристик (для каждой характеристики отдельный цвет):
начинается с большой буквы
длина меньше трёх символов
длина больше 6 символов
длина кратна двум
для всех прочих отдельный цвет.
цвет слова выбирается по очереди из списка цветов для каждого слова через счётчик. Когда счётчик доходит до края списка слов - он обнуляется и начинается заново.
цвет слова выбирается по очереди из списка цветов для каждого слова через счётчик. Счётчиком управляет функция, находящаяся в изменяемой переменной. Сначала это функция с инкрементом счётчика. Когда счётчик доходит до края списка цветов, нужно заменить функцию счётчика на функцию с декрементом. Когда счётчик доходит до нуля - заменить функцию счётчика на функцию с инкрементом и так далее.
Создай переменную с длинным текстом (например из этого урока) и вызови у этой переменной функцию colorizeWords и передай в неё по очереди каждую из функций, проверь результат в консоли.
 */

object Colors {
    const val RESET = "\u001B[0m"
    const val RED = "\u001B[31m"
    const val GREEN = "\u001B[32m"
    const val YELLOW = "\u001B[33m"
    const val BLUE = "\u001B[34m"
    const val PURPLE = "\u001B[35m"
    const val CYAN = "\u001B[36m"
    const val WHITE = "\u001B[37m"
}

fun String.colorize(color: String): String {
    return "$color$this${Colors.RESET}"
}

fun String.colorizeWords(fnc: (String) -> String) {
    val result = split(" ").joinToString(" ") {
        it.colorize(fnc(it))
    }
    println(result)
}

fun main() {
    println(2.highOrderFun02 { 1.simpleFun02("some string" )})
//    val colors = listOf(Colors.RED, Colors.BLUE, Colors.GREEN, Colors.PURPLE, Colors.YELLOW, Colors.CYAN)
//
//    val text = "Напиши функцию colorizeWords которая печатает слова из длинного предложения разбитого по пробелу разным цветом. Правило подбора цвета для каждого слова нужно передавать в виде функции, которая принимает слово и возвращает это же слово но уже \"в цвете\" через функцию colorize."
//
//    val ex1 = { word: String ->
//        when {
//            word[0].uppercase()[0] == word[0] -> Colors.YELLOW
//            word.length < 3 -> Colors.BLUE
//            word.length > 6 -> Colors.GREEN
//            word.length % 2 == 0 -> Colors.RED
//            else -> Colors.PURPLE
//        }
//    }
//
//    var counter = 0
//
//    val ex2 = { _: String ->
//        if (counter >= colors.size) counter = 0
//        colors[counter++]
//    }
//
//    var counterFunction = { counter++ }
//
//    val ex3 = { _: String ->
//        if (counter == colors.size - 1) {
//            counterFunction = { counter-- }
//        }
//        if (counter < 0) {
//            counter++
//            counterFunction = { counter++ }
//        }
//        colors[counterFunction()]
//    }
//
//    text.colorizeWords(ex1)
//
//    text.colorizeWords(ex2)
//
//    counter = 0
//
//    text.colorizeWords(ex3)
}