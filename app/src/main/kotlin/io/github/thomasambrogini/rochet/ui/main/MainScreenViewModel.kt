package io.github.thomasambrogini.rochet.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.thomasambrogini.rochet.data.CounterRepository
import io.github.thomasambrogini.rochet.ui.main.MainScreenUiState.Success
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainScreenViewModel(private val repository: CounterRepository) : ViewModel() {
  val uiState: StateFlow<MainScreenUiState> =
    repository.count
      .map<Int, MainScreenUiState>(::Success)
      .catch { emit(MainScreenUiState.Error(it)) }
      .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), MainScreenUiState.Loading)

  fun increment() {
    viewModelScope.launch { repository.update { it + 1 } }
  }

  fun decrement() {
    viewModelScope.launch { repository.update { if (it > 0) it - 1 else 0 } }
  }
}

sealed interface MainScreenUiState {
  object Loading : MainScreenUiState

  data class Error(val throwable: Throwable) : MainScreenUiState

  data class Success(val count: Int) : MainScreenUiState
}
