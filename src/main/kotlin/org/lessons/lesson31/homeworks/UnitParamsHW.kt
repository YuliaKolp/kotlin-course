package org.lessons.org.lessons.lesson31.homeworks

class PhoneNumberFormatter {

    fun formatPhoneNumber(phone: String): String {
        // 1. Очищаем строку от всех нечисловых символов
        var digits = phone.replace("\\D".toRegex(), "")

        // 2. Проверяем, что длина полученной строки равна 10 или 11
        if (digits.length != 10 && digits.length != 11) {
            throw IllegalArgumentException("Неверная длина номера: ожидается 10 или 11 цифр")
        }

        // 3. Если цифр 11, проверяем первый символ (8 или 7) и отбрасываем его
        if (digits.length == 11) {
            if (!digits.startsWith("7") && !digits.startsWith("8")) {
                throw IllegalArgumentException("Номер из 11 цифр должен начинаться с 7 или 8")
            }
            digits = digits.substring(1)
        }

        // 4. Разбиваем оставшиеся 10 цифр на фрагменты и формируем итоговую строку
        val code = digits.substring(0, 3)
        val part1 = digits.substring(3, 6)
        val part2 = digits.substring(6, 8)
        val part3 = digits.substring(8, 10)

        return "+7 $code $part1 $part2 $part3"
    }
}

fun main() {
    val formatter = PhoneNumberFormatter()

    println(formatter.formatPhoneNumber("8 (999) 123-45-67")) // +7 999 123 45 67
    println(formatter.formatPhoneNumber("9991234567"))        // +7 999 123 45 67
    println(formatter.formatPhoneNumber("+7-999-123-45-67"))  // +7 999 123 45 67
}
