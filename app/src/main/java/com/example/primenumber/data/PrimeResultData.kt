package com.example.primenumber.data

import com.example.primenumber.Constants.NOT_A_PRIME_NUMBER

data class PrimeResultData(val result: String = NOT_A_PRIME_NUMBER) {

    fun isPrime(): Boolean = result != NOT_A_PRIME_NUMBER

}