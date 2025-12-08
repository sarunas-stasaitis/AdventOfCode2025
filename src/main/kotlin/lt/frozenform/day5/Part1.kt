package lt.frozenform.day5

import lt.frozenform.common.Input
import org.jooq.lambda.tuple.Range

fun main() {
    var fresh = 0

    val ranges = mutableListOf<Range<Long>>()
    val items = mutableListOf<Long>()

    var parsingRanges = true
    for(line in Input(Main::class.java)) {
        if (parsingRanges) {
            if(line.isEmpty()) {
                parsingRanges = false
                continue
            }
            val ends = line.split("-")
            ranges.add(Range(ends[0].toLong(), ends[1].toLong()))
        } else {
            items.add(line.toLong())
        }
    }

    for(item in items) {
        var isFresh = ranges.any { it.contains(item) }
        if (isFresh) {
            fresh++
        }
    }

    println("Fresh: $fresh")

}