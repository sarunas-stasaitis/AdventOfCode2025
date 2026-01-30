package lt.frozenform.day6

import lt.frozenform.common.Input
import lt.frozenform.common.Matrix

fun main() {
    val matrix = Matrix.fromInput(Input(Main::class.java))

    val problems = mutableListOf<Matrix>()

    var prevProblemEnd = 0
    for (x in 0 until matrix.width) {
        val c = matrix.column(x)

        fun allSpace(col: Array<Char>): Boolean {
            return col.size == col.count { it == ' ' }
        }
        if (!allSpace(c)) {
            continue
        }

        val sm = matrix.submatrix(prevProblemEnd, 0, x - prevProblemEnd, matrix.height)
        problems.add(sm)
        prevProblemEnd = x + 1
    }
    val sm = matrix.submatrix(prevProblemEnd, 0, matrix.width - prevProblemEnd, matrix.height)
    problems.add(sm)

    val finalResult = problems
        .map { solveProblem(it) }
        .reduce { a, b -> a + b }

    println("Final result: $finalResult")


}

fun solveProblem(problem: Matrix): Long {
    val numbers = mutableListOf<Long>()

    val cols = problem.width
    val rows = problem.height - 1
    
    for (x in cols - 1 downTo 0) {
        val numberBuilder = mutableListOf<Char>()
        for (y in 0 until rows) {
            numberBuilder.add(problem[x, y])
        }
        val number = numberBuilder.joinToString("").trim().toLong()
        numbers.add(number)
    }

    val operationRow = problem.row(problem.height - 1)
    val operationStr = operationRow.joinToString("").trim()
    val result = when (operationStr) {
        "*" -> numbers.reduce { a, b -> a * b }
        "+" -> numbers.reduce { a, b -> a + b }
        else -> throw IllegalArgumentException("Unknown operation $operationStr")
    }
    return result
}