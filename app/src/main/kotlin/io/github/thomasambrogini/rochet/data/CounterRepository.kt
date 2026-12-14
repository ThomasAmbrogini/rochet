package io.github.thomasambrogini.rochet.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore("rochet")

interface CounterRepository {
    val count: Flow<Int>
    suspend fun update(transform: (Int) -> Int)
}

class DataStoreCounterRepository(private val dataStore: DataStore<Preferences>) : CounterRepository {
    override val count: Flow<Int> = dataStore.data.map { it[COUNT] ?: 0 }

    override suspend fun update(transform: (Int) -> Int) {
        dataStore.edit { it[COUNT] = transform(it[COUNT] ?: 0) }
    }

    private companion object {
        val COUNT = intPreferencesKey("count")
    }
}
