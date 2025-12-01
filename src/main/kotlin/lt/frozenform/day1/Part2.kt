package lt.frozenform.day1

import lt.frozenform.common.Input
import kotlin.math.abs

fun main() {
    var value = 50
    var actualPassword = 0

    Input(Main::class.java).forEach {
        print(it)

        val sign = if (it[0] == 'L') -1 else 1
        var increment = it.substring(1).toInt()
        //ungabunga
        while (abs(increment) > 0) {
            value += sign
            increment--
            if (value == 0 || abs(value) == 100) {
                value = 0
                actualPassword++
                print(" click")
            }
            if (value < 0) {
                value += 100
            }
        }
        println(" -> value = $value")
    }

    println("Actual password: $actualPassword")
}