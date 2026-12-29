package org.lessons.org.lessons.lesson31.homeworks
/*
Необходимо создать класс PhoneNumberFormatter, который будет иметь метод formatPhoneNumber принимающий и возвращающий
строку. Этот метод должен преобразовывать входящую строку в стандартизированный формат номера телефона РФ
+7 (XXX) XXX-XX-XX.  Если преобразование невозможно, то выдавать IllegalArgumentException.

Алгоритм преобразования следующий:
Очищаем строку от невалидных символов через замену всех нечисловых знаков на пустую строку. Делается это через replace,
который принимает regex выражение "\\D".toRegex() ( \\D - это выражение, которое находит все нечисловые значения)
Если длина полученной числовой строки не равна 10 или 11 знакам - выкидываем исключение
Если в строке 11 значений, то номер должен начинаться на 8 или 7, иначе выкидываем исключение что номер невалидный. Если
условие верное, то удаляем первый символ.
Создаём фрагменты номера с помощью substring и вставляем их в шаблон
 */
class PhoneNumberFormatter {

    fun formatPhoneNumber(phone: String): String{
        var formatPhone = phone.replace("\\D".toRegex(), "")

        if (formatPhone.length != 10 && formatPhone.length != 11) {
            throw IllegalArgumentException("Неверная длина номера (${formatPhone.length}): ожидается 10 или 11 цифр")
        }

        if (formatPhone.length == 11 ){
            if (formatPhone.startsWith("7") || formatPhone.startsWith("8")){
            formatPhone = formatPhone.substring(1)
            }
            else {
                throw IllegalArgumentException("Невалидный номер. Номер из 11 цифр должен начинаться с 7 или 8")
            }
        }

        formatPhone = "+7 (${formatPhone.substring(0, 3)}) " +
                "${formatPhone.substring(3, 6)}-" +
                "${formatPhone.substring(6, 8)}-" +
                "${formatPhone.substring(8, 10)}"

        return formatPhone
    }
}




fun main() {
    val formatter = PhoneNumberFormatter()
    println(formatter.formatPhoneNumber("8 (922) 941-11-11")) // -> `+7 (922) 941-11-11`
    println(formatter.formatPhoneNumber("79229411111")) // -> `+7 (922) 941-11-11`
    println(formatter.formatPhoneNumber("+7 922 941 11 11")) // -> `+7 (922) 941-11-11`
    println(formatter.formatPhoneNumber("9229411111")) // -> `+7 (922) 941-11-11`
    println(formatter.formatPhoneNumber("abc +7 922 941 11 11")) // -> `+7 (922) 941-11-11`
    println(formatter.formatPhoneNumber("12345")) // -> `IllegalArgumentException` (невалидный номер)
    println(formatter.formatPhoneNumber("+1 (922) 941-11-11")) // ->  `IllegalArgumentException` (невалидный номер)

}
