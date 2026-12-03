package d2

fun main() {
    var waypoint = "roygbv";
    var input = "vvvvvv".toList();
    var pos = 0;
    var posMoved = 0
    //part1
    for (c in input) {
        var localPos = 0
        do {
            pos++
            localPos++
            if(pos == 6) pos = 0;
        } while (c != waypoint[pos])
        posMoved += localPos
    }
    println(posMoved)

    val secondInput = "rybryb".toMutableList();
    pos = 0
    posMoved = 0
    val secondInputSize = secondInput.size
    repeat(secondInputSize) {
        val (letter, dist) = findMax(pos, secondInput, waypoint)
        posMoved += dist
        pos = waypoint.indexOf(letter)
        secondInput.remove(letter)
    }
    println(posMoved)


}

fun findMax(post: Int, bag: List<Char>, waypoint: String): Pair<Char, Int> {
    var bestLetter = bag[0]
    var bestDist = 0
    for (c in bag) {
        val d = distance(post, c, waypoint)
        if(d > bestDist) {
            bestLetter = c
            bestDist = d
        }
    }
    return Pair(bestLetter, bestDist)
}

fun distance(from: Int, target: Char, waypoint: String): Int {
    var p = from
    var steps = 0
    do {
        p++
        steps++
        if (p == 6) p = 0
    } while (target != waypoint[p])
    return steps
}
