package lt.frozenform.day1

import lt.frozenform.common.Input

fun main() {
    var value = 50
    var actualPassword = 0

    Input(Main::class.java).forEach {
        val sign = if (it[0] == 'L') -1 else 1
        val increment = it.substring(1).toInt()
        value += sign * increment
        print("value = $value")
        if (value % 100 == 0) {
            print(" <- Ding!")
            actualPassword++
        }
        println()
    }

    println("Actual password: $actualPassword")
}