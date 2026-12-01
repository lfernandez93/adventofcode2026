package d1

import util.File


fun main() {
    val entriesDescending = File().readInputAsInt(1).groupingBy { it }.eachCount().entries
        .sortedByDescending { it.value }

    //part 1
    val mul1 = entriesDescending
        .take(3)
        .map { it.key }
        .toList()
        .fold(1L) { acc, i -> acc * i }
    println(mul1)

    //part2
    val mul2 = entriesDescending
        .takeLast(3)
        .map { it.key }
        .toList()
        .fold(1L) { acc, i -> acc * i }
    println(mul2)


}