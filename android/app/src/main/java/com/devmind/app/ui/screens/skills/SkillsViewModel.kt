package com.devmind.app.ui.screens.skills

import androidx.lifecycle.ViewModel
import com.devmind.app.data.model.Skill
import com.devmind.app.data.repository.SkillsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class SkillsViewModel @Inject constructor(repo: SkillsRepository) : ViewModel() {
    private val all = repo.all()
    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query
    fun setQuery(v: String) { _query.value = v }
    fun filtered(): List<Skill> {
        val q = _query.value.lowercase()
        return if (q.isBlank()) all else all.filter { it.name.lowercase().contains(q) || it.description.lowercase().contains(q) }
    }
}