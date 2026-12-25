import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PrimeNumberTest {
    @Test
    fun `finds the primes up to 20`() {
        assertEquals(listOf(2, 3, 5, 7, 11, 13, 17, 19), primesUpTo(20))
    }

    @Test
    fun `numbers below 2 are not prime`() {
        for (number in listOf(1, 0, -7, Int.MIN_VALUE)) assertFalse(number.isPrime(), "$number")
        assertEquals(emptyList(), primesUpTo(1))
    }

    @Test
    fun `both ways agree`() {
        assertEquals((0..10_000).filter { it.isPrime() }, primesUpTo(10_000))
    }

    @Test
    fun `works for the largest Int`() {
        assertTrue(Int.MAX_VALUE.isPrime())
        assertFalse((46_337 * 46_337).isPrime())
    }
}
