package org.lessons.org.lessons.lesson26.homeworks

import java.io.File
import java.io.Writer
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import kotlin.random.Random

/*
Задача 1
Создайте текстовый файл workspace/task1/example.txt. Запишите в него строку "Hello, Kotlin!", а затем проверьте,
существует ли файл. Реши задачу с использованием scope функции без создания переменной.
 */

fun createFile01(filePath:String, strToWrite: String) {
    with(File(filePath)) {
        /*
        Работа с папками, а не файлами. Если вызвать mkdirs() напрямую у файла
        (File("workspace/task1/example.txt").mkdirs()), система создаст папку с названием example.txt. Чтобы создать
        именно папку task1, а файл положить внутрь нее, мы сначала обращаемся к parentFile.
        */
        parentFile?.mkdirs()
//        if (exists()) {
//            println("Файл $path существует")
//        } else {
//            createNewFile()
//            writeText(strToWrite)
//        }
        if (createNewFile()) {
            writeText(strToWrite)
            println("Файл '$path' создан. Записана одна строка")
        } else {
            println("Файл уже существует")
        }
        if (exists()) {
            println("Файл '$path' существует")
        } else {
            println("Файл '$path' не найден")
        }
    }
}

fun createDirGetAbsPath02(dirName:String):File = File(dirName).apply {
        mkdirs()
        println("Указанный путь директория: ${isDirectory}")
        println("Aбсолютный путь: ${absolutePath}")
    }

fun createNestedDirs03(parentDir: String, nestedDir00: String, nestedDir01: String, nestedDir02: String) =
    File(parentDir).apply {
        mkdirs()
        resolve(nestedDir00).apply {
            resolve(nestedDir01).mkdirs()
            resolve(nestedDir02).mkdirs()
            val dirContent  = list()?.toList()?: emptyList()
            if (!(dirContent.containsAll(listOf(nestedDir01, nestedDir02)))){
                println("'$nestedDir00' is empty")
            }
        }
    }

fun delDir04(dirName: String, dirNameToDel: String) {
    File(dirName).apply {
        mkdirs()
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss")
        val timeStamp = LocalDateTime.now().format(formatter)
        println(timeStamp)
        resolve(timeStamp).apply {
            mkdirs()
            for (i in 1..3) {
                resolve("$timeStamp-0$i").apply {
                    mkdirs()
                    resolve("file_$i.txt").writeText("$timeStamp $i")
                }
            }

        }
    }
    //File(dirNameToDel).deleteRecursively()
}

fun readFile05(filePath: String) {
    File(filePath).run {
        parentFile?.mkdirs()
        writeText("") // создаст новый или перезапишет существующий файл
        for (i in 1..3) {
            appendText("key$i=${Random.nextInt(1, 100)}\n")
        }
        readLines().forEach { line ->
            println(line.substringAfter("="))
        }
    }
}

fun walkRecursively06(dirPath: String) {
    File(dirPath).run {
        val (dirs, files) = walk().partition { it.isDirectory }
        dirs.forEach { println(it.path) }
        files.forEach { println(it.path) }
    }

}

fun checkReadMe07(dirPath:String, fileName: String, textToWrite: String) {
    File(dirPath, fileName).run {
        parentFile?.mkdirs()
        if (exists()) {
            println("Файл найден")
            if (readLines().contains(textToWrite)) {
                println("Текст найден")
            } else {
                println("Текст не найден")
            }

        } else {
            println("Файл не существует. Файл будет создан")
            writeText(textToWrite)
        }
    }
}

/*
Задача 8
Создайте файлы
workspace/task8/data/1/4/prod/data14.mysql
workspace/task8/data/2/3/prod/data23.mysql
workspace/task8/data/5/2/prod/data52.mysql
Создайте директорию workspace/task8/backup и скопируйте туда файлы из workspace/task8/data сохраняя структуру
директорий. Для копирования используй метод copyTo. Для получения относительного пути начиная от data используй
relativeTo от пути до файла, передавая в него путь до базовой директории (то-есть data). Полученный relative
фрагмент можно присоединить к пути бэкапа через resolve и таким образом получить путь назначения копирования,
например workspace/task8/backup/1/4/prod/data14.mysql сохраняя весь относительный путь.
 */

fun copyFiles08(filesList: List<String>, sourceFolder: String, destinationDir: String) {
    val srcDir = File(sourceFolder)
    val destDir = File(destinationDir)
    destDir.mkdirs()

    // читерство
    // srcDir.copyRecursively(target = destDir, overwrite = true)

    filesList.forEach{filePath ->
        File(filePath).apply {
            parentFile?.mkdirs()
            if (!(exists())) {createNewFile()}
            copyTo(destDir.resolve(relativeTo(srcDir)), overwrite = true)

        }
    }
}

fun main() {
    /*
    Задача 1
    Создайте текстовый файл workspace/task1/example.txt. Запишите в него строку "Hello, Kotlin!", а затем проверьте,
    существует ли файл. Реши задачу с использованием scope функции без создания переменной.
     */
    //createFile01("workspace/task1/example.txt", "Hello, Kotlin!")

    /*
    Задача 2
    Создайте директорию workspace/task2/testDir. Проверьте, является ли она директорией, и выведите её абсолютный путь.
     */
    //createDirGetAbsPath02("workspace/task2/testDir")

    /*
    Задача 3
    Создайте директорию workspace/task3/structure. Внутри директории structure создайте папку myDir с двумя вложенными
    поддиректориями subDir1 и subDir2. Проверьте, что myDir действительно содержит эти поддиректории. Используй scope
    функции для минимизации создания переменных а так же метод file.resolve("myDir") для создания нового объекта File
    путём добавления к существующему пути ещё одной секции. И так же для других директорий.
     */
    //createNestedDirs03("workspace/task3/structure", "myDir", "subDir1", "subDir2")

    /*
    Задача 4
    Создайте директорию workspace/task4/temp. Внутри директории temp создайте несколько вложенных файлов и директорий.
    Удалите директорию workspace/task4 со всем содержимым
     */
    //delDir04("workspace/task4/temp", "workspace/task4")

    /*
    Задача 5
    Создайте файл workspace/task5/config/config.txt. запишите в него список параметров (в формате ключ=значение), а
    затем прочитайте файл и выведите только значения.
     */
    //readFile05("workspace/task5/config/config.txt")

    /*
    Задача 6
    Пройди по всем вложенным директориям workspace и выведи в консоль сначала пути директорий, а потом пути файлов
     */
    //walkRecursively06("workspace")

    /*
    Задача 7
    Создайте директорию workspace/task7/docs. Проверь, есть ли файл с именем readme.md. Если файла нет, создайте его и
    запишите текст "This is a README file.". Проверьте текст в файле.
     */
    //checkReadMe07("workspace/task7/docs", "readme.md", "This is a README file.")

    /*
    Задача 8
    Создайте файлы
    workspace/task8/data/1/4/prod/data14.mysql
    workspace/task8/data/2/3/prod/data23.mysql
    workspace/task8/data/5/2/prod/data52.mysql
    Создайте директорию workspace/task8/backup и скопируйте туда файлы из workspace/task8/data сохраняя структуру
    директорий. Для копирования используй метод copyTo. Для получения относительного пути начиная от data используй
    relativeTo от пути до файла, передавая в него путь до базовой директории (то-есть data). Полученный relative
    фрагмент можно присоединить к пути бэкапа через resolve и таким образом получить путь назначения копирования,
    например workspace/task8/backup/1/4/prod/data14.mysql сохраняя весь относительный путь.
     */
    val filesList = listOf("workspace/task8/data/1/4/prod/data14.mysql",
        "workspace/task8/data/2/3/prod/data23.mysql",
        "workspace/task8/data/5/2/prod/data52.mysql")
    copyFiles08(filesList, "workspace/task8/data","workspace/task8/backup" )

}

/*
Задача повышенной сложности. За неё можно получить дополнительный рейтинг после демонстрации решения.
Задача "Шифровальщик"
Цель задания:

Практика работы с файлами в Kotlin.
Использование интерфейсов и реализация классов в Kotlin.
Задача:

Вам необходимо создать простую систему шифрования файлов. Система должна уметь находить файлы по указанному расширению, шифровать содержимое найденных файлов и записывать зашифрованные данные в новые файлы. Оригинальные файлы нужно переместить в директорию backup с сохранением их относительных путей.

Шаги реализации:

Определите два интерфейса:

FileProcessor с методами:
findFilesByExtension(extension: String, directory: File): List<File>
encryptFiles(files: List<File>, encryptor: Encryptor)
moveToBackup(files: List<File>, backupDir: File, base: File)
Encryptor с методом:
encrypt(content: String): String
Реализуйте два класса:

FileProcessorImpl, реализующий FileProcessor.
EncryptorImpl, реализующий Encryptor.
Создайте класс EncryptionManager, который:

Принимает объекты FileProcessor и Encryptor в своём конструкторе.
Имеет метод encryptFilesInDirectory(directory: File, backupDir: File, extension: String), который инициирует процесс поиска, шифрования и перемещения файлов.
Условия выполнения:

Используйте простой алгоритм шифрования, например, сдвиг символов на фиксированное число позиций в алфавите.
При перемещении файлов в директорию backup сохраняйте относительные пути файлов относительно исходной директории.
Для тестирования создайте несколько тестовых файлов разных типов и выполните шифрование.
Тестирование:

Проверьте работу системы шифрования на разных директориях и файлах.
Убедитесь, что зашифрованные файлы корректно создаются, а оригинальные файлы переносятся в директорию backup.
Протестируйте систему на различных типах файлов и разных уровнях вложенности директорий.
 */