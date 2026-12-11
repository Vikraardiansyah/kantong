package io.github.vikraardiansyah.kantong.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.vikraardiansyah.kantong.Category
import io.github.vikraardiansyah.kantong.Expense
import io.github.vikraardiansyah.kantong.data.ExpenseRepository
import io.github.vikraardiansyah.kantong.data.InMemoryExpenseRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

data class KantongUiState(val expenses: List<Expense> = emptyList(), val isLoading: Boolean = true)

class KantongViewModel(
    private val repo: ExpenseRepository = InMemoryExpenseRepository(),
) : ViewModel() {
    private val _state = MutableStateFlow(KantongUiState())
    val state: StateFlow<KantongUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            delay(1000.milliseconds)
            _state.update { s -> s.copy(expenses = repo.getAll(), isLoading = false) }
        }
    }

    fun add(name: String, category: Category, amount: Long) {
        val isValid = name.isNotBlank() && amount > 0
        if (isValid) {
            repo.add(name, category, amount)
            _state.update { s -> s.copy(expenses = repo.getAll()) }
        }
    }

    fun delete(id: Int) {
        repo.delete(id)
        _state.update { s -> s.copy(expenses = repo.getAll()) }
    }
}