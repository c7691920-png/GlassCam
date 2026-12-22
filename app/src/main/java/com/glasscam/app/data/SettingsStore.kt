package com.glasscam.app

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

data class Settings(val grid: Boolean = true, val timer: Int = 0, val wide: Boolean = false, val uhd: Boolean = false, val filter: Int = 0, val mark: Boolean = false)

private val Context.store by preferencesDataStore("settings")
private val GRID = booleanPreferencesKey("grid")
private val TIMER = intPreferencesKey("timer")
private val WIDE = booleanPreferencesKey("wide")
private val FILTER = intPreferencesKey("filter")
private val MARK = booleanPreferencesKey("mark")
private val UHD = booleanPreferencesKey("uhd")

fun Context.settingsFlow() = store.data.map { Settings(it[GRID] ?: true, it[TIMER] ?: 0, it[WIDE] ?: false, it[UHD] ?: false, it[FILTER] ?: 0, it[MARK] ?: false) }
suspend fun Context.save(s: Settings) {
    store.edit { it[GRID] = s.grid; it[TIMER] = s.timer; it[WIDE] = s.wide; it[UHD] = s.uhd; it[FILTER] = s.filter; it[MARK] = s.mark }
}
