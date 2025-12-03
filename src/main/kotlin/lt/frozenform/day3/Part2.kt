package lt.frozenform.day3

import lt.frozenform.common.BCD
import lt.frozenform.common.BCD.Companion.toBCD
import lt.frozenform.common.Input
import java.util.TreeMap

fun main() {

    var sum = 0L

    Input(Main::class.java).seq()
        .map { it.toBCD() }
        .forEach {
            println(it)
            val size = it.size
            val indicesMap = digitIndices(it)

            val finalJ = BCD(12)
            val success = setNextDigit(0, 0, it, finalJ, indicesMap)
            if (!success) {
                throw IllegalStateException("Could not find J for I=$it")
            }

            println("J: $finalJ")
            sum += finalJ.toLong()
        }

    println("Sum: $sum")


}

fun setNextDigit(digitIndex: Int, minAllowedIndex: Int, source: BCD, target: BCD, indices: TreeMap<Byte, MutableList<Int>>): Boolean {
    if (digitIndex == 12) {
        return true
    }


    var maxDigit = 9.toByte()
    while (maxDigit > 0) {
        val found = findCandidateDigitIndex(maxDigit, minAllowedIndex, indices)
        if (found == null) {
            maxDigit--
            continue
        }

        if (setNextDigit(digitIndex + 1, found + 1, source, target, indices)) {
            target[digitIndex] = source[found]
            return true
        } else {
            maxDigit--
        }
    }

    return false
}

fun findCandidateDigitIndex(
    maxDigit: Byte,
    minAllowedIndex: Int,
    indices: TreeMap<Byte, MutableList<Int>>
): Int? {
    for (digit in indices.keys.reversed().filter { it <= maxDigit }) {
        val digitIndices = indices[digit]!!
        val filtered = digitIndices.filter { it >= minAllowedIndex }
        if (filtered.isNotEmpty()) {
            return filtered.first()
        }
    }
    return null
}

fun digitIndices(n: BCD): TreeMap<Byte, MutableList<Int>> {
    val map = TreeMap<Byte, MutableList<Int>>()
    for (i in 0 until n.size) {
        val digit = n[i]
        map.computeIfAbsent(digit) { mutableListOf() }
            .add(i)
    }
    return map
}