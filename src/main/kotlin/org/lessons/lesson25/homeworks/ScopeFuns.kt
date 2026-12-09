package org.lessons.org.lessons.lesson25.homeworks

/*
Задания для работы со scope функциями
Давайте создадим два класса, которые будут использоваться в заданиях для демонстрации работы scope функций с
преобразованием объектов и инициализацией или обновлением полей. Классы будут представлять собой Person и Employee, где
Employee может быть создан на основе данных класса Person.
Классы для выполнения заданий Person Employee
*/
class Person(val name: String, val age: Int) {
   var email: String = ""
}

class Employee(val name: String, val age: Int, val position: String) {
   var email: String = ""
   var department: String = "General"
}

/*
Создайте функцию, принимающую объект Person и выводящую информацию об объекте в консоль в красивом,
отформатированном виде. Используй with для создания контекста Person и возможности использовать поля объекта напрямую
без обращения к переменной.
 */
fun printPerson(person: Person) {
    with(person) {
        println(
            """
            Here is person info:
                Name: $name
                Age: $age
            """.trimIndent())
    }

}

fun Person?.toEmployee(position: String, depart: String): Employee? {
    return this?.let {
        Employee(it.name, it.age, position).apply {
            email = it.email
            department = depart
        }
    }
}
fun myFunction()  {
    val list = List(10000000) { (0..10000).random() }
    list.sorted()
}

fun timeTracker(funToMeasure: () -> Unit): Long {
    val start = System.currentTimeMillis()
    funToMeasure()
    val end = System.currentTimeMillis()
    return (end - start)
}

//  В Kotlin для примитивных типов вроде Long вместо run с this принято использовать let с именованным параметром
fun timeTrackerItScope(funToMeasure: () -> Unit) =
    System.currentTimeMillis().let{start ->
        funToMeasure()
        System.currentTimeMillis() - start
    }

fun timeTrackerRunScope(funToMeasure: () -> Unit) : Long{
    return System.currentTimeMillis().run{
        funToMeasure()
        System.currentTimeMillis() - this
    }
}

fun main() {
    /*
    Задание 1. Функция высшего порядка.
    Создайте функцию timeTracker, которая принимает другую функцию в качестве аргумента и измеряет время её выполнения.
    Функция timeTracker должна возвращать затраченное время в миллисекундах. Для измерения времени используйте
    System.currentTimeMillis() до и после выполнения переданной функции.
     */
    println("Задание 1. Время выполнения функции ${timeTracker(::myFunction)} миллисекунд plain")
    println("Задание 1. Время выполнения функции ${timeTrackerItScope(::myFunction)} миллисекунд It")
    println("Задание 1. Время выполнения функции ${timeTrackerRunScope(::myFunction)} миллисекунд Run")

    // Задание 2: Использование apply для инициализации объекта Employee
    // Создайте объект Employee и используйте apply для инициализации его полей email и department.
    val employee = Employee(name = "John", age = 30, position = "developer").apply {
        email = "$name-$position@mail.com"
        department = "kotlin_dep"
    }
    println("Задание 2. ${employee.email}")
    println("Задание 2. ${employee.department}")

    /*
    Задание 3: Использование also для логирования
    Создайте функцию, принимающую объект Person и выводящую информацию об объекте в консоль в красивом,
    отформатированном виде. Используй with для создания контекста Person и возможности использовать поля объекта
    напрямую без обращения к переменной.
    Создайте объект Person и используйте also для добавления почты и печати данных в консоль с помощью метода который
    только что создали.
    */
    println("Задание 3.")
    val person = Person(name = "Jane", age = 30).also {
        it.email = "${it.name}@mail.com"
        printPerson(it)
    }

    /*
    Задание 4: Использование with для преобразование Person в Employee
    Создайте объект класса Person. Используйте функцию with, чтобы создать из этого объекта Employee, указав
    дополнительно должность. Возвращаемым значением должен быть новый объект Employee.
     */
    println("Задание 4.")
    val person04 = Person(name = "Jane", age = 30)
    val employee04 = with(person04) {
        Employee(name = name, age = age, position = "QA")
    }
    println(
        """
            Here is employee info:
                Name: ${employee04.name}
                Age: ${employee04.age}
                Position: ${employee04.position}
            """.trimIndent()
    )
    /*
    Задание 5: Использование run для преобразования и инициализации Employee
    Перепиши предыдущую задачу на использование run вместо with.
     */
    val employee05 = person04.run {
        Employee(name = "${name}Mari", age = age, position = "QA").apply {
            email = "$name@mail.com"
            department = "QA_dep"
        }
    }
    println("Задание 5. Employee is ${employee05.name}")

    /*
    Задание 6: Использование let для безопасного преобразования Person в Employee
    Создайте функцию toEmployee, которая расширяет класс Person, который может быть null. В функции используйте
    функцию let для создания Employee, только если объект Person не null. В противном случае возвращается null
     */
    val nullablePerson: Person? = null
    val employee06null = nullablePerson.toEmployee("QA", "Testing") // вернет null без ошибок

    val person06: Person? = Person("Alex", 25).apply { email = "alex@mail.com" }
    val employee06 = person06.toEmployee("Dev", "Mobile") // вернет готовый Employee

    employee06?.run {
        println(
            """
        Задание 6.
        Here is employee info:
            Name: $name
            Age: $age
            Position: $position
        """.trimIndent()
        )
    } ?: println("Задание 6. Сотрудник не создан (Person is null)")

}