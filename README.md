# Kotlin Prime Number

[![CI](https://github.com/halilozel1903/KotlinPrimeNumber/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/KotlinPrimeNumber/actions/workflows/ci.yml)

A small Kotlin program that finds prime numbers.

A **prime number** is greater than 1 and can only be divided evenly by 1 and itself. 7 is prime. 9 is not, because 3 × 3 = 9.

## Testing one number

```kotlin
fun Int.isPrime(): Boolean {
    if (this < 2) return false
    var divisor = 2
    while (divisor <= this / divisor) {
        if (this % divisor == 0) return false
        divisor++
    }
    return true
}
```

If a number has a divisor above its square root, it also has one below it. So the loop can stop at the square root: about 46,000 steps for the largest `Int`, not 2 billion.

## Finding all primes up to a limit

`primesUpTo` uses the sieve of Eratosthenes. It takes each prime in turn and crosses out its multiples. What is left is prime.

<img src="docs/screenshots/output.png" width="562" alt="Terminal with the output of ./gradlew -q run">

Both functions are in [`Main.kt`](src/main/kotlin/Main.kt).

## Run

You need JDK 17 or newer. The Gradle wrapper downloads the rest.

```sh
./gradlew run
./gradlew test
```

## Support

If this project helps you, you can [buy me a coffee](https://www.buymeacoffee.com/halilozel1903).

## License

MIT, see [LICENSE](LICENSE).
