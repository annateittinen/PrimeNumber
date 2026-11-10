package com.example.primenumber.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.primenumber.Constants.INPUT_DEFAULT
import com.example.primenumber.data.PrimeDomainData
import com.example.primenumber.data.PrimeResultData
import com.example.primenumber.data.PrimeState
import com.example.primenumber.repository.PrimeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PrimeViewModel(val primeRepository: PrimeRepository = PrimeRepository()): ViewModel() {

    private val _input : MutableStateFlow<String> = MutableStateFlow(INPUT_DEFAULT)
    val input: StateFlow<String> = _input.asStateFlow()

    private val _result : MutableStateFlow<PrimeState> = MutableStateFlow(PrimeState.Failure.NotAPrime())
    val result : StateFlow<PrimeState> = _result.asStateFlow()

    init {
        Log.d("test1", "PrimeViewModel init")
        getPrimeAndTwinPrime(input.value)
    }

    fun getPrimeAndTwinPrime(num: String)  {

        Log.d("test1", "PrimeViewModel getPrimeAndTwinPrime num=$num ; input=${input.value}")

        _input.update { num }

        viewModelScope.launch {
            val primeAndTwin: PrimeResultData = primeRepository.getPrimeAndTwinPrime(num)

            when (primeAndTwin) {
                is PrimeResultData.Prime -> _result.update {
                    PrimeState.Success(primeAndTwin.convertToPrimeDomainData())
                }
                is PrimeResultData.NotAPrime -> _result.update {
                    PrimeState.Failure.NotAPrime()
                }
                is PrimeResultData.ExceedsMax -> _result.update {
                    PrimeState.Failure.ExceedsIntMax()
                }
            }
        }
    }
}

private fun PrimeResultData.convertToPrimeDomainData() =
    PrimeDomainData(output = result)