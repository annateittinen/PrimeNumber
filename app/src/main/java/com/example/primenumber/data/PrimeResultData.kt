package com.example.primenumber.data

import com.example.primenumber.Constants.INT_MUST_BE_LESS_EQUAL_TO_MAX
import com.example.primenumber.Constants.NOT_A_PRIME_NUMBER

sealed class PrimeResultData(val result: String = NOT_A_PRIME_NUMBER) {
    class Prime(result: String): PrimeResultData(result = result)

    class NotAPrime: PrimeResultData(result = NOT_A_PRIME_NUMBER)

    class ExceedsMax: PrimeResultData(result = INT_MUST_BE_LESS_EQUAL_TO_MAX)
}