package lt.frozenform.day4

import lt.frozenform.common.Matrix

fun main() {

    var count = 0

    val m = Matrix.fromInput(Main::class.java)

    for (cell in m) {
        if (cell.value != '@') {
            continue
        }

        val neigboringRolls = m.neighborsBounded(cell)
            .count { it.value == '@' } - 1
        // pseuddcemtre visada bus ritinys kurio aplinka skaičiuojama

        if (neigboringRolls < 4) {
            count += 1
        }

    }


    println("Count: $count")


}