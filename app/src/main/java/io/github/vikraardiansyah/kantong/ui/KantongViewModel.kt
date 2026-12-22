package io.github.vikraardiansyah.kantong.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.vikraardiansyah.kantong.data.Category
import io.github.vikraardiansyah.kantong.data.Expense
import io.github.vikraardiansyah.kantong.data.ExpenseRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.YearMonth
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

data class KantongUiState(
    val expenses: List<Expense> = emptyList(),
    val isLoading: Boolean = true,
    val month: YearMonth = YearMonth.now()
)

private fun LocalDate.toYearMonth(): YearMonth = YearMonth.from(this)

@HiltViewModel
class KantongViewModel @Inject constructor(
    private val repo: ExpenseRepository
) : ViewModel() {
    private val isLoading = MutableStateFlow(true)
    private val selectedMonth = MutableStateFlow(YearMonth.now())
    val state: StateFlow<KantongUiState> =
        combine(repo.getAll(), isLoading, selectedMonth) { expenses, loading, month ->
            KantongUiState(
                expenses = expenses.filter { it.date.toYearMonth() == month },
                isLoading = loading,
                month = month
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = KantongUiState(),
        )

    val summary: StateFlow<Map<Category, Long>> =
        combine(repo.getAll(), selectedMonth) { expenses, month ->
            expenses.filter { it.date.toYearMonth() == month }.groupBy { it.category }
                .mapValues { (_, items) -> items.sumOf { it.amount } }
        }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyMap(),
            )

    private val _events = Channel<String>()
    val events: Flow<String> = _events.receiveAsFlow()

    init {
        viewModelScope.launch {
            delay(1000.milliseconds)
            isLoading.value = false
        }
    }

    fun add(name: String, category: Category, amount: Long) {
        val isValid = name.isNotBlank() && amount > 0
        if (isValid) {
            viewModelScope.launch {
                repo.add(name, category, amount)
            }
        }
    }

    fun previousMonth() {
        selectedMonth.update { m -> m.minusMonths(1) }
    }

    fun nextMonth() {
        selectedMonth.update { m -> m.plusMonths(1) }
    }

    fun delete(id: Int) {
        viewModelScope.launch {
            repo.delete(id)
            _events.send("Expense deleted")
        }
    }
}