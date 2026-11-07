package com.example.primenumber.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.primenumber.Constants.NOT_A_PRIME_NUMBER
import com.example.primenumber.repository.PrimeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PrimeViewModel(val primeRepository: PrimeRepository = PrimeRepository()): ViewModel() {

    val _result : MutableStateFlow<String> = MutableStateFlow(NOT_A_PRIME_NUMBER)
    val result : StateFlow<String> = _result.asStateFlow()

    fun getPrimeAndTwinPrime(num: String)  {
        viewModelScope.launch(context = Dispatchers.Default) {
            val primeAndTwin= primeRepository.getPrimeAndTwinPrime(num)
            _result.update { primeAndTwin }
        }
    }
}