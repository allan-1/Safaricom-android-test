package com.allanmaina.safusers.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.allanmaina.safusers.domain.model.User
import com.allanmaina.safusers.domain.usecase.InitialImportUseCase
import com.allanmaina.safusers.domain.usecase.ObserveUsersUseCase
import com.allanmaina.safusers.domain.usecase.SearchUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class UserListUiState(
    val users: List<User> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val importProgress: ImportProgress = ImportProgress.Idle,
    val error: String? = null,
)

sealed interface ImportProgress {
    object Idle : ImportProgress
    object Downloading : ImportProgress
    object Importing : ImportProgress
    object Done : ImportProgress
}

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
class UserListViewModel @Inject constructor(
    private val initialImportUseCase: InitialImportUseCase,
    private val observeUsersUseCase: ObserveUsersUseCase,
    private val searchUsersUseCase: SearchUsersUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(UserListUiState())
    val uiState: StateFlow<UserListUiState> = _uiState

    private val searchQuery = MutableStateFlow("")

    val users: StateFlow<List<User>> = searchQuery
        .debounce(300L)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            if (query.isBlank()) observeUsersUseCase()
            else searchUsersUseCase(query)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList(),
        )

    init {
        triggerInitialImportIfNeeded()
    }

    private fun triggerInitialImportIfNeeded() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, importProgress = ImportProgress.Downloading) }

            val result = initialImportUseCase()

            result.fold(
                onSuccess = {
                    _uiState.update {
                        it.copy(isLoading = false, importProgress = ImportProgress.Done, error = null)
                    }
                },
                onFailure = { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            importProgress = ImportProgress.Idle,
                            error = throwable.toReadableMessage(),
                        )
                    }
                }
            )
        }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        searchQuery.value = query
    }

    fun onRetry() {
        _uiState.update { it.copy(error = null) }
        triggerInitialImportIfNeeded()
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}

private fun Throwable.toReadableMessage(): String = when {
    message?.contains("timeout", ignoreCase = true) == true ->
        "Connection timed out. Check your internet and try again."
    message?.contains("Unable to resolve host", ignoreCase = true) == true ->
        "No internet connection. Please connect and try again."
    message?.contains("JSON", ignoreCase = true) == true ->
        "Failed to parse data. The server returned unexpected content."
    else -> "Something went wrong: ${message ?: "Unknown error"}"
}
