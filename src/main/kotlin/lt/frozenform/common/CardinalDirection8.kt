package lt.frozenform.common

enum class CardinalDirection8 {

    N(0, -1),
    NE(1, -1),
    E(1, 0),
    SE(1, 1),
    S(0, 1),
    SW(-1, 1),
    W(-1, 0),
    NW(-1, -1);

    val dx: Int
    val dy: Int

    constructor(dx: Int, dy: Int) {
        this.dx = dx
        this.dy = dy
    }

    fun cw(): CardinalDirection8 {
        return when (this) {
            N -> NE
            NE -> E
            E -> SE
            SE -> S
            S -> SW
            SW -> W
            W -> NW
            NW -> N
        }
    }

    fun ccw(): CardinalDirection8 {
        return when (this) {
            N -> NW
            NW -> W
            W -> SW
            SW -> S
            S -> SE
            SE -> E
            E -> NE
            NE -> N
        }
    }

}