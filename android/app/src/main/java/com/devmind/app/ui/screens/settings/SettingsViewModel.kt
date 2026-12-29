package com.devmind.app.ui.screens.settings

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor() : ViewModel() {
    private val _localOnly = MutableStateFlow(true)
    val localOnly: StateFlow<Boolean> = _localOnly
    private val _theme = MutableStateFlow("dark")
    val theme: StateFlow<String> = _theme
    fun setLocalOnly(v: Boolean) { _localOnly.value = v }
    fun setTheme(v: String) { _theme.value = v }
}