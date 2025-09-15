package br.com.victorino.mvvm.presentation.profile

import androidx.lifecycle.ViewModel
import br.com.victorino.domain.user.UserUseCase
import br.com.victorino.mvvm.presentation.mappers.UserModelMapper
import br.com.victorino.mvvm.presentation.models.CatModel
import br.com.victorino.mvvm.presentation.models.UserModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileScreenViewModel @Inject constructor(private val userUseCase: UserUseCase) : ViewModel(){
    private val _user = MutableStateFlow(
        UserModel(name = "", bio = "", photoURL = "",
            following = 0, followers =  0,
            favoriteCats = listOf()))
    val user: StateFlow<UserModel> = _user

    init {
        CoroutineScope(Dispatchers.IO).launch{
           _user.value = UserModelMapper.map(userUseCase.fetchUser())
        }

    }
}