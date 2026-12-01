package util

import java.io.File as JFile
class File {
    fun <T> readInput(day: Int, parse: (String) -> T): List<T> {
        return JFile("src/d$day/input.txt")
        .readLines()
            .map(parse)
    }

    fun <T> readTest(day: Int, parse: (String) -> T): List<T> {
        return JFile("src/d$day/test.txt")
            .readLines()
            .map(parse)
    }

    fun readTestAsInt(day: Int): List<Int> {
        return readTest(day, String::toInt)
    }

    fun readInputAsInt(day: Int): List<Int> {
        return readInput(day, String::toInt)
    }
}