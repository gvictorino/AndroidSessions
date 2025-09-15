package br.com.victorino.mvi.presentation.home

import androidx.lifecycle.ViewModel
import br.com.victorino.domain.cats.CatUseCase
import br.com.victorino.mvi.presentation.mappers.CatModelMapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeScreenViewModel @Inject constructor(private val catUseCase: CatUseCase) : ViewModel(){
    private val _homeState = MutableStateFlow(HomeState())
    val homeState: StateFlow<HomeState> = _homeState

    fun handleIntent(intent: HomeIntent) {
        when (intent) {
            is HomeIntent.OnFetch -> fetch()
            is HomeIntent.OnClick -> onCatClicked()
        }
    }

   private fun fetch(){
        CoroutineScope(Dispatchers.IO).launch{
            _homeState.value = _homeState.value.copy(isLoading = true, error = null)
            delay(900)
            try {
                val cats = catUseCase.fetchCats()
                _homeState.value = _homeState.value.copy(
                    cats = cats.map { CatModelMapper.map(it) } ,
                    isLoading = false
                )
            } catch (e: Exception) {
                _homeState.value = _homeState.value.copy(
                    isLoading = false,
                    error = e.message.toString()
                )
            }
        }
   }


    private fun onCatClicked(){
        // You can deal with analytics here for example (:
    }
}