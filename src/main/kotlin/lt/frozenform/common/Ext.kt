package lt.frozenform.common

import org.jooq.lambda.Seq

object Ext {

    fun Array<Char>.string(): String {
        return this.joinToString("")
    }

    fun <T> Iterable<T>.seq(): Seq<T> {
        return Seq.seq(this)
    }

}