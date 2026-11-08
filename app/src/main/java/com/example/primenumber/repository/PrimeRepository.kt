package com.example.primenumber.repository

import com.example.primenumber.data.PrimeResultData
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PrimeRepository {

    suspend fun getPrimeAndTwinPrime(num: String,
                             dispatcher: CoroutineDispatcher = Dispatchers.Default)
    : PrimeResultData = withContext(dispatcher) {

        if (num.isEmpty()) return@withContext getPrimeAndTwinPrime(0)

        try {
            return@withContext getPrimeAndTwinPrime(num.toInt())
        } catch (e: NumberFormatException) {
            return@withContext PrimeResultData.ExceedsMax()
        }
    }

    private fun getPrimeAndTwinPrime(num: Int) : PrimeResultData {
        if (num.isPrime()) {
            val twinPrime = num.twinPrime()
            twinPrime?.let {
                return PrimeResultData.Prime("$num, $it")
            }
            return PrimeResultData.Prime(num.toString())
        }
        return PrimeResultData.NotAPrime()
    }
}

private fun Int.isPrime() : Boolean {
    if (this < 2) return false
    if ((this % 2) == 0) return false

    var i = 2
    while ((i * i) <= this) { // 2 * 2 <= 17; 3 * 3 <= 17; 4 * 4 <= 17; 5 * 5 <= 17
        if ((this % i) == 0) return false
        ++i
    }

    return true
}

private fun Int.twinPrime() : Int? {
    if (this.isPrime()) {
        val less = this - 2
        val next = this + 2
        if (less.isPrime()) return less
        if (next.isPrime()) return next
    }
    return null
}