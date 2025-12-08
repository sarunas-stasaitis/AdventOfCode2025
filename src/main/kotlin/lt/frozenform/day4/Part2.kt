package lt.frozenform.day4

import lt.frozenform.common.Matrix
import lt.frozenform.common.Point

fun main() {

    var count = 0
    var iteration = 0

    val m = Matrix.fromInput(Main::class.java)

    while (true) {
        print("Iteration: ${++iteration}")

        val rollToRemove = mutableListOf<Point>()

        for (x in 0 until m.width) {
            for (y in 0 until m.height) {
                val cell = m[x, y]
                if (cell != '@') {
                    continue
                }

                val neigboringRolls = m.neighbours8(x, y)
                    .values
                    .count { it.value == '@' }

                if (neigboringRolls < 4) {
                    rollToRemove.add(Point(x, y))
                }
            }
        }

        if (rollToRemove.isEmpty()) {
            println(", no more rolls to remove")
            break
        }
        count += rollToRemove.size

        println(", remove: ${rollToRemove.size}")

        for (pt in rollToRemove) {
            m[pt] = '.'
        }
    }


    println("Count: $count")


}