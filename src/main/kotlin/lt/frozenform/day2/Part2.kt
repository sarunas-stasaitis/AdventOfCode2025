package lt.frozenform.day2

import lt.frozenform.common.BCD.Companion.toBCD
import lt.frozenform.common.Ext.seq
import lt.frozenform.common.Input
import org.jooq.lambda.tuple.Range

fun main() {

    val ranges = Input(Main::class.java)
        .onlyLine()
        .split(",")
        .seq()
        .map {
            val ends = it.split("-")
            Range(ends[0].toBCD(), ends[1].toBCD())
        }
        .toList()

    var sum = 0L

    for (range in ranges) {
        println(range)

        val current = range.v1.copy()
        val end = range.v2

        while (current <= end) {
            val chunks = current.equalSizedChunks()
            if (chunks.isNotEmpty()) {
                for((s, c) in chunks) {
                    if(c.toSet().size == 1) {
                        println("   ($s) $current")
                        sum += current.toLong()
                        break
                    }
                }
            }

            current.increment()
        }
    }

    println("Sum: $sum")


}

//fun nextInvalid(n : Long) : Long {
//    val str = n.toString().let {
//        if (it.length % 2 != 0) "1$it" else it
//    }
//}