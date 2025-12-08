package lt.frozenform.day5

import lt.frozenform.common.Input
import org.jooq.lambda.tuple.Range

fun main() {
    //294146099251669 too low
    //344486348901788


    var fresh = 0L

    val ranges = mutableListOf<Range<Long>>()

    for (line in Input(Main::class.java)) {
        if (line.isEmpty()) {
            break
        }
        val ends = line.split("-")
        ranges.add(Range(ends[0].toLong(), ends[1].toLong()))

    }

    var r = 0
    outer@ while (r < ranges.size) {
        val range = ranges[r]
        for (r2 in r + 1 until ranges.size) {
            val range2 = ranges[r2]
            if (range.intersect(range2).isPresent) {
                val joined = Range(
                    minOf(range.v1, range2.v1),
                    maxOf(range.v2, range2.v2)
                )
                ranges[r] = joined
                ranges.removeAt(r2)
                continue@outer
            }
        }
        r++
    }

    for(range in ranges) {
        fresh += (range.v2 - range.v1 + 1)
    }


    println("Fresh: $fresh")

}