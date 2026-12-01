package org.lessons.org.lessons.lesson23.homeworks

/*
1.	Создай функцию, которая принимает список чисел и возвращает среднее арифметическое всех чётных чисел этого списка.
С помощью require проверь, что список не пустой.
    1.	Создай аналогичную анонимную функцию.
    2.	Создай аналогичное лямбда выражение с указанием типа.
    3.	Создай лямбда выражение без указания типа.
    4.	Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных (в том числе пустого).
*/


fun evenNumsAverage0101(inList: List<Int>): Double {
    require(inList.isNotEmpty())
    val evens = inList.filter { it % 2 == 0 }
    return if (evens.isEmpty()) 0.0
        else evens.average()
}

/*
2.	Создай функцию, которая принимает большое число и возвращает сумму цифр этого числа. Сделай проверку, что входящее
число больше нуля. Подсказка: для парсинга символа в число можно использовать функцию digitToInt()
    1.	Создай аналогичную анонимную функцию.
    2.	Создай аналогичное лямбда выражение с указанием типа.
    3.	Создай лямбда выражение без указания типа.
    4.	Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.
 */

fun digitNumSum(inValue:Long):Int {
    require(inValue > 0)
    return inValue.toString().sumOf { it.digitToInt() }

}

/*
 3.	Создай функцию-расширение списка чисел, которая будет возвращать множество дубликатов чисел (встречающихся в списке более одного раза).
    1.	Создай аналогичную анонимную функцию.
    2.	Создай аналогичное лямбда выражение с указанием типа.
    3.	Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.
 */


fun List<Int>.duplicates(): Set<Int> {
    return toSet().associate { element ->
        element to this.count { it == element }
    }.filter { it.value > 1 }
        .keys
}


fun main() {

    val intList = listOf(1, 2, 3, 4, 5, 6)
    val oddsList = listOf(1, 3, 5, 7, 9)
    val emptyList = emptyList<Int>()
    val singleEvenList = listOf(1, 2, 3, 5, 7, 9)

    println("#1-4 Cреднее арифметическое")
    println( evenNumsAverage0101(intList))

    // 1 - 1 Cреднее арифметическое всех чётных чисел. Анонимная функция
    val listAverage = fun (inList: List<Int>): Double {
        require(inList.isNotEmpty())
        val evens = inList.filter { it % 2 == 0 }
        return if (evens.isEmpty()) 0.0
        else evens.average()
    }
    println(listAverage(intList))

    // 1 - 2 Cреднее арифметическое всех чётных чисел. Лямбда выражение с указанием типа
    val lambdaWithTypeAverage: (List<Int>) -> Double = {inList ->
        require(intList.isNotEmpty())
        val evens = inList.filter { it % 2 == 0 }
        if (evens.isEmpty()) 0.0 else evens.average()
    }
    println(lambdaWithTypeAverage(intList))

    //1 - 3 Cреднее арифметическое всех чётных чисел. Лямбда выражение без указания типа
    val lambdaWithoutTypeAverage= {inList: List<Int> ->
        require(intList.isNotEmpty())
        val evens = inList.filter { it % 2 == 0 }
        if (evens.isEmpty()) 0.0 else evens.average()
    }
    println("#1-4 tests")
    println(lambdaWithoutTypeAverage(intList))
    println(lambdaWithoutTypeAverage(emptyList))
    println(lambdaWithoutTypeAverage(oddsList))
    println(lambdaWithoutTypeAverage(singleEvenList))


    println("2 - 2 Сумма цифр")
    val bigNum = 123456L
    println(digitNumSum(bigNum))

    //2 - 2 Сумма цифр - Создай аналогичную анонимную функцию.
    val digitSum = fun (inValue:Long):Int {
        require(inValue > 0)
        return inValue.toString().sumOf { it.digitToInt() }
    }
    println(digitSum(bigNum))

    // 2-3 Сумма цифр - лямбда выражение с указанием типа.
    val lambdaDigitSum: (inValue:Long) -> Int ={inValue ->
        require(inValue > 0)
       inValue.toString().sumOf { it.digitToInt() }
    }
    println(lambdaDigitSum(bigNum))

    // 2-4 Сумма цифр - лямбда выражение без указаня типа.
    val lambdaDigitSumNoType = { inValue: Long ->
        require(inValue > 0)
        inValue.toString().sumOf { it.digitToInt() }
    }
    println(lambdaDigitSumNoType(bigNum))

    println("Задание 3")
    val d1 = fun List<Int>.(): Set<Int> {
        return toSet().associate { element ->
            element to this.count { it == element }
        }.filter { it.value > 1 }
            .keys
    }
    val d11: List<Int>.() -> Set<Int> = {
        toSet().associate { element ->
            element to this.count { it == element }
        }.filter { it.value > 1 }
            .keys
    }
    val l = listOf(0, 1, 2, 4, 2, 5, 6, 5, 7)
    println(l.d11())

}
