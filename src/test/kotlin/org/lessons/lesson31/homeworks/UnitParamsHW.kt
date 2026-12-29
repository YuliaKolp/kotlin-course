package org.lessons.lesson31.homeworks

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import org.lessons.org.lessons.lesson31.homeworks.PhoneNumberFormatter

class PhoneNumberFormatterTest {

    private val formatter = PhoneNumberFormatter()
    companion object {
        @JvmStatic
        fun validPhones() = listOf(
            arrayOf("8 (922) 941-11-11", "+7 (922) 941-11-11"),
            arrayOf("79229411111", "+7 (922) 941-11-11"),
            arrayOf("+7 922 941 11 11", "+7 (922) 941-11-11"),
            arrayOf("9229411111", "+7 (922) 941-11-11"),
            arrayOf("abc +7 922 941 11 11", "+7 (922) 941-11-11"),
            arrayOf("phone # +7 922 rubbish 941 11 11", "+7 (922) 941-11-11"),
        )

        @JvmStatic
        fun inValidPhones() = listOf(
            "12345",
            "+1 (922) 941-11-11",
            "",
            "qwerty"
        )
    }

    @ParameterizedTest
    @MethodSource("validPhones")
    fun formatValidPhonesTest(source: String, expected: String) {
        val actual = formatter.formatPhoneNumber(source)
        assertEquals(expected, actual)
    }

    @ParameterizedTest
    @MethodSource("inValidPhones")
    fun invalidPhoneTest(source: String) {

        assertThrows(IllegalArgumentException::class.java) {
            formatter.formatPhoneNumber(source)
        }
    }

}