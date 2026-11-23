package org.lessons.org.lessons.lesson22.homeworks

/*
Задание 12. Создай свой тип исключения в отдельном файле, наследуемый от RuntimeException и принимающий
IndexOutOfBoundsException тип в качестве аргумента. Напиши код, который спровоцирует выброс IndexOutOfBoundsException,
перехвати его с помощью try-catch и в блоке catch выведи сообщение в консоль и сделай выброс своего типа исключения.
 */

class MyExceptionExample12 (cause: IndexOutOfBoundsException): RuntimeException (cause)


fun main() {
    val list = listOf(10, 20, 30)

    try {
        println(list[5])
    } catch (e: IndexOutOfBoundsException) {
        println("IndexOutOfBoundsException is caught: ${e.message}")
        throw MyExceptionExample12(e)
    }
}