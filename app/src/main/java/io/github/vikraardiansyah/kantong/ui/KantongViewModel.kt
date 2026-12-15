package io.github.vikraardiansyah.kantong.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.vikraardiansyah.kantong.Category
import io.github.vikraardiansyah.kantong.Expense
import io.github.vikraardiansyah.kantong.data.ExpenseRepository
import io.github.vikraardiansyah.kantong.data.InMemoryExpenseRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

data class KantongUiState(val expenses: List<Expense> = emptyList(), val isLoading: Boolean = true)

class KantongViewModel(
    private val repo: ExpenseRepository = InMemoryExpenseRepository(),
) : ViewModel() {
    private val isLoading = MutableStateFlow(true)
    val state: StateFlow<KantongUiState> =
        combine(repo.getAll(), isLoading) { expenses, loading ->
            KantongUiState(expenses = expenses, isLoading = loading)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = KantongUiState(),
        )

    val summary: StateFlow<Map<Category, Long>> = repo.getAll()
        .map { expenses ->
            expenses.groupBy { it.category }.mapValues { (_, items) -> items.sumOf { it.amount } }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyMap(),
        )

    init {
        viewModelScope.launch {
            delay(1000.milliseconds)
            isLoading.value = false
        }
    }

    fun add(name: String, category: Category, amount: Long) {
        val isValid = name.isNotBlank() && amount > 0
        if (isValid) {
            repo.add(name, category, amount)
        }
    }

    fun delete(id: Int) {
        repo.delete(id)
    }
}