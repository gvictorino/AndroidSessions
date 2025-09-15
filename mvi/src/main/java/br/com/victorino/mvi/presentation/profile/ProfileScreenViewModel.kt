package br.com.victorino.mvi.presentation.profile

import androidx.lifecycle.ViewModel
import br.com.victorino.domain.user.UserUseCase
import br.com.victorino.mvi.presentation.details.DetailsIntent
import br.com.victorino.mvi.presentation.details.DetailsState
import br.com.victorino.mvi.presentation.mappers.UserModelMapper
import br.com.victorino.mvi.presentation.models.UserModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileScreenViewModel @Inject constructor(private val userUseCase: UserUseCase) : ViewModel(){
    private val _profileState = MutableStateFlow(ProfileState())
    val profileState: StateFlow<ProfileState> = _profileState

    fun handleIntent(intent: ProfileIntent) {
        when (intent) {
            is ProfileIntent.OnFetch -> fetch()
        }
    }

    private fun fetch(){
        CoroutineScope(Dispatchers.IO).launch{
            _profileState.value = _profileState.value.copy(isLoading = true, error = null)
            delay(900)

            try {
                val user = userUseCase.fetchUser()
                _profileState.value = _profileState.value.copy(user = UserModelMapper.map(user),
                    isLoading = false)
            } catch (e: Exception){
                _profileState.value = _profileState.value.copy(
                    isLoading = false,
                    error = e.message.toString()
                )
            }
        }
    }
}