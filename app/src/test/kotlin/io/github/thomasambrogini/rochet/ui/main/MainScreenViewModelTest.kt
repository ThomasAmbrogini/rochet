package io.github.thomasambrogini.rochet.ui.main

import io.github.thomasambrogini.rochet.data.CounterRepository
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Test

class MainScreenViewModelTest {
  @Test
  fun uiState_initiallyLoading() = runTest {
    val viewModel = MainScreenViewModel(FakeCounterRepository())
    assertEquals(MainScreenUiState.Loading, viewModel.uiState.first())
  }
}

private class FakeCounterRepository : CounterRepository {
  private val state = MutableStateFlow(0)
  override val count: Flow<Int> = state

  override suspend fun update(transform: (Int) -> Int) {
    state.value = transform(state.value)
  }
}
