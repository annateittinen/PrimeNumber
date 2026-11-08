package com.example.primenumber.data

import com.example.primenumber.Constants.INT_MUST_BE_LESS_EQUAL_TO_MAX
import com.example.primenumber.Constants.NOT_A_PRIME_NUMBER

sealed class PrimeState(val result: PrimeDomainData) {

    data class Success(val output: PrimeDomainData): PrimeState(output)

    sealed class Failure(output: PrimeDomainData = PrimeDomainData(NOT_A_PRIME_NUMBER)) : PrimeState(output) {

        class NotAPrime : Failure(PrimeDomainData(output = NOT_A_PRIME_NUMBER))
        class ExceedsIntMax : Failure(PrimeDomainData(output = INT_MUST_BE_LESS_EQUAL_TO_MAX))

    }

}