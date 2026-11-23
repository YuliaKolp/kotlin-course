package org.lessons.org.lessons.lesson22.homeworks
/*
Задание 11. Создай свой тип исключения в отдельном файле, наследуемый от AssertionError и принимающий текст. Выброси
это исключение в main
 */
class MyExceptionExample(excpMessage: String): AssertionError (excpMessage)

fun main() {
    throw MyExceptionExample("My pretty assertion error")
}