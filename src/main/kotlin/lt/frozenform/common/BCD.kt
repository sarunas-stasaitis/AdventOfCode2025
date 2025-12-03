package lt.frozenform.common

class BCD(): Number(), Comparable<BCD>, Iterable<Byte> {

    companion object {

        fun String.toBCD(): BCD {
            val bcd = BCD()
            bcd.digits = ByteArray(this.length)
            for (i in this.indices) {
                bcd.digits[i] = (this[i] - '0').toByte()
            }
            return bcd
        }

    }

    constructor(vararg digits: Byte) : this() {
        this.digits = ByteArray(digits.size)
        System.arraycopy(digits, 0, this.digits, 0, digits.size)
    }

    constructor(size: Int) : this() {
        this.digits = ByteArray(size)
    }

    private var digits: ByteArray = ByteArray(1)

    val size: Int
        get() = digits.size

    operator fun get(index: Int): Byte {
        return digits[index]
    }

    operator fun set(index: Int, value: Byte) {
        digits[index] = value
    }

    fun increment(): BCD {
        for (i in digits.indices.reversed()) {
            if (digits[i] < 9) {
                digits[i] = (digits[i] + 1).toByte()
                return this
            } else {
                digits[i] = 0
            }
        }
        // all digits were 9, need to expand
        val newDigits = ByteArray(digits.size + 1)
        newDigits[0] = 1
        System.arraycopy(digits, 0, newDigits, 1, digits.size)
        digits = newDigits
        return this
    }

    fun halves(): Array<BCD>? {
        if (digits.size % 2 != 0) {
            return null
        }
        val mid = digits.size / 2
        val firstHalf = BCD()
        val secondHalf = BCD()
        firstHalf.digits = ByteArray(mid)
        secondHalf.digits = ByteArray(mid)
        System.arraycopy(digits, 0, firstHalf.digits, 0, mid)
        System.arraycopy(digits, mid, secondHalf.digits, 0, mid)
        return arrayOf(firstHalf, secondHalf)
    }

    fun equalSizedChunks() : Map<Int, Array<BCD>> {
        val result = mutableMapOf<Int, Array<BCD>>()
        for(chunkSize in 1..(digits.size / 2)) {
            if(digits.size % chunkSize != 0) {
                continue
            }
            val chunksCount = digits.size / chunkSize
            val chunks = Array(chunksCount) { BCD() }
            for(i in 0 until chunksCount) {
                chunks[i].digits = ByteArray(chunkSize)
                System.arraycopy(digits, i * chunkSize, chunks[i].digits, 0, chunkSize)
            }
            result[chunkSize] = chunks
        }
        return result
    }

    override fun compareTo(other: BCD): Int {
        if (this.size != other.size) {
            return this.size - other.size
        }
        for (i in this.digits.indices) {
            if (this.digits[i] != other.digits[i]) {
                return this.digits[i] - other.digits[i]
            }
        }
        return 0
    }

    fun copy(): BCD {
        val copy = BCD()
        copy.digits = ByteArray(this.digits.size)
        System.arraycopy(this.digits, 0, copy.digits, 0, this.digits.size)
        return copy
    }

    override fun toByte(): Byte {
        return toLong().toByte()
    }

    override fun toDouble(): Double {
        return toLong().toDouble()
    }

    override fun toFloat(): Float {
        return toLong().toFloat()
    }

    override fun toInt(): Int {
        return toLong().toInt()
    }

    override fun toShort(): Short {
        return toLong().toShort()
    }

    override fun toLong(): Long {
        var result = 0L
        for (digit in digits) {
            result = result * 10 + digit
        }
        return result
    }

    override fun iterator(): Iterator<Byte> {
        return digits.iterator()
    }

    override fun toString(): String {
        return digits.joinToString("")
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as BCD

        return digits.contentEquals(other.digits)
    }

    override fun hashCode(): Int {
        return digits.contentHashCode()
    }
}