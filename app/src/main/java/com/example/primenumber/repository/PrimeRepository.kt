package com.example.primenumber.repository

import com.example.primenumber.Constants.NOT_A_PRIME_NUMBER
import com.example.primenumber.data.PrimeResultData

class PrimeRepository {

    fun getPrimeAndTwinPrime(num: String) : PrimeResultData {
        if (num.isEmpty()) return getPrimeAndTwinPrime(0)

        return getPrimeAndTwinPrime(num.toInt())
    }

    private fun getPrimeAndTwinPrime(num: Int) : PrimeResultData {
        if (num.isPrime()) {
            val twinPrime = num.twinPrime()
            twinPrime?.let {
                return PrimeResultData("$num, $it")
            }
            return PrimeResultData(num.toString())
        }
        return PrimeResultData(NOT_A_PRIME_NUMBER)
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