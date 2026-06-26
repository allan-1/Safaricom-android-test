package com.allanmaina.safusers.viewmodel


import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.allanmaina.safusers.domain.model.User
import com.allanmaina.safusers.domain.usecase.ObserveUserByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

sealed interface UserDetailUiState {
    object Loading : UserDetailUiState
    data class Success(val user: User) : UserDetailUiState
    data class Error(val message: String) : UserDetailUiState
    object NotFound : UserDetailUiState
}

@HiltViewModel
class UserDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    observeUserById: ObserveUserByIdUseCase,
) : ViewModel() {

    // userId is injected by Navigation Compose via SavedStateHandle — no manual arg parsing.
    private val userId: String = checkNotNull(savedStateHandle["userId"])

    val uiState: StateFlow<UserDetailUiState> = observeUserById(userId)
        .map { user ->
            when (user) {
                null -> UserDetailUiState.NotFound
                else -> UserDetailUiState.Success(user)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = UserDetailUiState.Loading,
        )
}
