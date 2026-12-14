package io.github.thomasambrogini.rochet.ui.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import io.github.thomasambrogini.rochet.R
import io.github.thomasambrogini.rochet.data.DataStoreCounterRepository
import io.github.thomasambrogini.rochet.data.dataStore
import io.github.thomasambrogini.rochet.ui.theme.RochetTheme

@Composable
fun MainScreen(
    onItemClick: (NavKey) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MainScreenViewModel = mainScreenViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when (val state = uiState) {
        MainScreenUiState.Loading -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        is MainScreenUiState.Success -> {
            MainScreen(
                count = state.count,
                onIncrement = viewModel::increment,
                onDecrement = viewModel::decrement,
                modifier = modifier,
            )
        }
        is MainScreenUiState.Error -> {
            Text("Error loading data: ${state.throwable.message}")
        }
    }
}

@Composable
private fun mainScreenViewModel(): MainScreenViewModel {
    val context = LocalContext.current.applicationContext
    return viewModel { MainScreenViewModel(DataStoreCounterRepository(context.dataStore)) }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun MainScreen(
    count: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.app_name)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier.padding(innerPadding).fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Counter(count, onClick = onIncrement, Modifier.weight(1f).fillMaxWidth())
            Decrement(onClick = onDecrement, Modifier.fillMaxWidth())
        }
    }
}

@Composable
fun Counter(count: Int, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        modifier = modifier.padding(16.dp),
        shape = RoundedCornerShape(24.dp),
        onClick = onClick,
    ) {
        Text("$count", style = MaterialTheme.typography.displayLarge)
    }
}

@Composable
fun Decrement(onClick: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(
        modifier = modifier.padding(horizontal = 16.dp).padding(bottom = 16.dp),
        onClick = onClick,
    ) {
        Text("Decrement")
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainScreenPreview() {
    RochetTheme { MainScreen(count = 12, onIncrement = {}, onDecrement = {}) }
}

