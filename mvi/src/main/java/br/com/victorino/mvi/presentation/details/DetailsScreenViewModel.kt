package br.com.victorino.mvi.presentation.details

import androidx.lifecycle.ViewModel
import br.com.victorino.domain.cats.CatUseCase
import br.com.victorino.mvi.presentation.home.HomeIntent
import br.com.victorino.mvi.presentation.home.HomeState
import br.com.victorino.mvi.presentation.mappers.CatModelMapper
import br.com.victorino.mvi.presentation.models.CatModel

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsScreenViewModel @Inject constructor(private val catUseCase: CatUseCase) : ViewModel(){
    private val _detailsState = MutableStateFlow(DetailsState())
    val detailsState: StateFlow<DetailsState> = _detailsState

    fun handleIntent(intent: DetailsIntent) {
        when (intent) {
            is DetailsIntent.OnFetch -> fetchByName(intent.name)
            is DetailsIntent.OnFavorite -> onToggleFavorite()
        }
    }


    fun fetchByName(name: String){
        CoroutineScope(Dispatchers.IO).launch{
            _detailsState.value = _detailsState.value.copy(isLoading = true, error = null)
            delay(900)
            try {
                val catDetail = catUseCase.fetchCatByName(name)
                _detailsState.value = _detailsState.value.copy(
                    isLoading = false,
                    cat = catDetail?.let { CatModelMapper.map(it) }
                )
            } catch (e: Exception) {
                _detailsState.value = _detailsState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }

    fun onToggleFavorite(){

    }
}