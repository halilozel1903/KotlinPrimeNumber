fun main() {
    val limit = 20
    println("Prime numbers up to $limit: ${primesUpTo(limit).joinToString()}")
}

/** A prime number is greater than 1 and can only be divided evenly by 1 and itself. */
fun Int.isPrime(): Boolean {
    if (this < 2) return false
    // A divisor above the square root has a partner below it, so checking up to the root is enough.
    var divisor = 2
    while (divisor <= this / divisor) {
        if (this % divisor == 0) return false
        divisor++
    }
    return true
}

/** The sieve of Eratosthenes: crosses out the multiples of each prime. Faster than testing each number. */
fun primesUpTo(limit: Int): List<Int> {
    if (limit < 2) return emptyList()
    val isCrossedOut = BooleanArray(limit + 1)
    return buildList {
        for (number in 2..limit) {
            if (isCrossedOut[number]) continue
            add(number)
            var multiple = number.toLong() * number
            while (multiple <= limit) {
                isCrossedOut[multiple.toInt()] = true
                multiple += number
            }
        }
    }
}
