package lt.frozenform.day6

import lt.frozenform.common.Input
import org.jooq.lambda.tuple.Range

fun main() {
    val floors = Input(Main::class.java).map {
        it.trim().split("\\s+".toRegex())
    }

    val problems = floors[0].size
    val maxFloor = floors.size - 1

    val results = mutableListOf<Long>()

    for(i in 0 until problems) {
        val problemNumbers = mutableListOf<Long>()
        for(f in 0 until maxFloor) {
            val current = floors[f][i].toLong()
            problemNumbers.add(current)
        }
        print(problemNumbers)
        val ads: (Int, Int) -> Int = { a, b -> a + b }
        val func : (Long, Long) -> Long = when(floors.last()[i]) {
            "*" -> { a, b -> a * b}
            "+" -> { a, b -> a + b}
            else -> throw IllegalArgumentException("Unknown operation ${floors.last()[i]}")
        }
        val result = problemNumbers.reduce(func)
        println(" = $result")
        results.add(result)
    }

    val finalResult = results.reduce { a, b -> a + b }

    println("Final result: $finalResult")

}