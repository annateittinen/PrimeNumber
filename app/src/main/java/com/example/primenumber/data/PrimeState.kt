package com.example.primenumber.data

import com.example.primenumber.Constants.NOT_A_PRIME_NUMBER

sealed class PrimeState(val result: PrimeDomainData) {

    data class PrimeStateSuccess(val output: PrimeDomainData): PrimeState(output)

    data class PrimeStateFailure(val output: PrimeDomainData = PrimeDomainData(NOT_A_PRIME_NUMBER)) : PrimeState(output)
}