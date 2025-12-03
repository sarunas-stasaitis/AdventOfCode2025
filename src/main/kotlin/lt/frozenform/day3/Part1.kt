package lt.frozenform.day3

import lt.frozenform.common.BCD
import lt.frozenform.common.BCD.Companion.toBCD
import lt.frozenform.common.Input

fun main() {

    var sum = 0

    Input(Main::class.java).seq()
        .map { it.toBCD() }
        .forEach {
            println(it)
            var maxJ = BCD(0)
            for (i in 0 until it.size) {
                for (j in i + 1 until it.size) {
                    val bankJ = BCD(it[i], it[j])
                    maxJ = if (bankJ > maxJ) bankJ else maxJ
                }
            }
            println("    $maxJ")
            sum += maxJ.toInt()
        }

    println("Sum: $sum")


}