package org.lessons.org.lessons.lesson22.homeworks

fun auxFun(intArg: Int) {
    require(intArg >= 0)

}

fun recursiveFunction() {
    recursiveFunction() // Бесконечный рекурсивный вызов
}

fun execptionsExamples_01_09(){

    val numListNulls: List<Int>? = null
    try {
        println("${numListNulls!!.size}")
    }
    catch (e: NullPointerException){
        println("#1 NullPointerException is caught")}

    val numList: MutableList<Int?> = mutableListOf(1,null, 2,3)
    try {
        println("${numList[numList.size]}")
    }

    catch (e: IndexOutOfBoundsException){
        println("#2 IndexOutOfBoundsException is caught")
    }

    try {
        println(numList as Int)
    }
    catch (e: ClassCastException){
        println("#3 ClassCastException is caught")
    }


    try {
        auxFun(-1)
        //val list = ArrayList<String>(-5)
    }
    catch (e: IllegalArgumentException){
        println("#4 IllegalArgumentException is caught")
    }



    try {
        val number = "1 abc"
        println(number.toInt())
    }
    catch (e: NumberFormatException){
        println("#5 NumberFormatException  is caught")
    }

    try {
        numList.forEach{item ->
            val validItem = checkNotNull(item)
            //println(validItem)
        }
    }
    catch (e: IllegalStateException){
        println("#6 IllegalStateException is caught")
    }



    try {
        var i = 0L
        val hugeList: MutableList<Long> = mutableListOf()
        while (true){
            hugeList.add(i* i)
            i += 1
            if (i % 1000000 == 0L) {
                println("--Step #$i-- 7.\tOutOfMemoryError")
            }
            //println("--Step #$i-- 7.\tOutOfMemoryError")
        }
    }
    catch (e: OutOfMemoryError){
        println("#7 OutOfMemoryError is caught")
    }

    try {
        recursiveFunction()
    }
    catch (e: StackOverflowError){
        println("#8 StackOverflowError is caught")
    }


}

/*
Задание 10. Напиши функцию, которая принимает nullable аргумент типа Any и в блоке try/catch выполни набор действий с
этим аргументом которые могут потенциально вызвать одно из исключений в этом же порядке:
1.	NullPointerException
2.	IndexOutOfBoundsException
3.	ClassCastException
4.	IllegalArgumentException
5.	NumberFormatException
6.	IllegalStateException
В блоке catch перехватывай исключение с общим типом Throwable а внутри через when определи тип исключения и выведи
сообщение с названием исключения. Сразу после when выброси перехваченное исключение через throw, чтобы прекратить
работу программы. Если аргумент функции не вызвал исключение, то выведи текст, сообщающий что переданный аргумент
фантастически хорош!
 */
fun execptionsExamples_10(inValue: Any?) {

    try {
        // 1. NullPointerException (если передан null)
        val nonNullArg = inValue!!

        // 2. IndexOutOfBoundsException (если передан пустой список/строка или не коллекция, к которой нельзя обратиться по индексу, лучше привести к List перед этим, но чтобы соблюсти строгий порядок 2 -> 3, используем оператор индексации или приведение)
        // Важно: чтобы сначала сработал IndexOutOfBoundsException, а потом ClassCastException, проверим через список:
        @Suppress("UNCHECKED_CAST")
        val list = nonNullArg as List<Any> // Если это не List, при обращении по индексу ниже упадет ClassCastException, но для строгого порядка можно сделать так:

        // 2. IndexOutOfBoundsException (обращаемся к 3-му элементу, индекс 2)
        val thirdElement = list[2]

        // 3. ClassCastException (пытаемся привести 1-й элемент к String)
        val firstStr = list[0] as String

        // 4. IllegalArgumentException (первая строка должна быть не пустой)
        require(firstStr.isNotEmpty()) { "Первый элемент не должен быть пустым" }

        // 5. NumberFormatException (пытаемся превратить 2-й элемент в число Int)
        val secondStr = list[1] as String
        val number = secondStr.toInt()

        // 6. IllegalStateException (число должно быть положительным)
        check(number > 0) { "Число должно быть больше нуля" }

        // Если ни одна из проверок не упала:
        println("Переданный аргумент фантастически хорош!")

    } catch (e: Throwable) {
        when (e) {
            is NullPointerException -> println("Поймано исключение: NullPointerException")
            is IndexOutOfBoundsException -> println("Поймано исключение: IndexOutOfBoundsException")
            is ClassCastException -> println("Поймано исключение: ClassCastException")
            is IllegalArgumentException -> println("Поймано исключение: IllegalArgumentException")
            is NumberFormatException -> println("Поймано исключение: NumberFormatException")
            is IllegalStateException -> println("Поймано исключение: IllegalStateException")
            else -> println("Поймано другое исключение: ${e::class.simpleName}")
        }
        throw e
    }

}

fun main() {
    execptionsExamples_01_09()

    // Вызовет успех ("Переданный аргумент фантастически хорош!"):
    execptionsExamples_10(listOf("Привет", "42", "Третий"))

    // Примеры для вызова каждого исключения по очереди (раскомментируйте нужный):
    execptionsExamples_10(null)                          // 1. NullPointerException
    execptionsExamples_10(listOf("Один"))                // 2. IndexOutOfBoundsException (нет индекса 2)
    execptionsExamples_10(listOf(123, "42", "Третий"))   // 3. ClassCastException (123 не String)
    execptionsExamples_10(listOf("", "42", "Третий"))    // 4. IllegalArgumentException (пустая строка)
    execptionsExamples_10(listOf("Привет", "abc", "3"))  // 5. NumberFormatException ("abc" не Int)
    execptionsExamples_10(listOf("Привет", "-5", "3"))   // 6. IllegalStateException (-5 <= 0)


}