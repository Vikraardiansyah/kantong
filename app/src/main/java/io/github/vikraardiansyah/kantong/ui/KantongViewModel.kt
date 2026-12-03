package io.github.vikraardiansyah.kantong.ui

import androidx.lifecycle.ViewModel
import io.github.vikraardiansyah.kantong.Expense
import io.github.vikraardiansyah.kantong.data.ExpenseRepository
import io.github.vikraardiansyah.kantong.data.InMemoryExpenseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class KantongUiState(val expenses: List<Expense> = emptyList())

class KantongViewModel(
    private val repo: ExpenseRepository = InMemoryExpenseRepository(),
) : ViewModel() {
    private val _state = MutableStateFlow(KantongUiState())
    val state: StateFlow<KantongUiState> = _state.asStateFlow()

    fun add(name: String, category: String, amount: Long) {
        val isValid = name.isNotBlank() && category.isNotBlank() && amount > 0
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