package com.devmind.app.ui.screens.onboarding

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor() : ViewModel() {
    private val _page = MutableStateFlow(0)
    val page: StateFlow<Int> = _page
    val pages = listOf(
        "Welcome" to "Build software with a team of AI agents.",
        "Local-first" to "Run models on your own PC with Ollama.",
        "Connect" to "Pair your PC node to execute and build.",
    )
    fun next() { if (_page.value < pages.lastIndex) _page.value++ }
    fun skip() { _page.value = pages.lastIndex }
}