package io.github.vikraardiansyah.kantong.data

import io.github.vikraardiansyah.kantong.Category
import io.github.vikraardiansyah.kantong.Expense
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDate

class InMemoryExpenseRepository : ExpenseRepository {
    private val _expenses = MutableStateFlow<List<Expense>>(
        listOf(
            Expense(0, "Nasi goreng", Category.FOOD, 25_000, LocalDate.now().minusMonths(1)),
            Expense(1, "Nasi padang", Category.FOOD, 35_000, LocalDate.now()),
            Expense(2, "Train", Category.TRANSPORT, 5_000, LocalDate.now().plusMonths(1)),
        )
    )
    private var nextId = _expenses.value.maxOf { it.id } + 1

    override fun getAll(): Flow<List<Expense>> = _expenses.asStateFlow()

    override suspend fun add(name: String, category: Category, amount: Long) {
        _expenses.update { e -> e + Expense(nextId, name, category, amount) }
        nextId++
    }

    override suspend fun delete(id: Int) {
        _expenses.update { e -> e.filter { it.id != id } }
    }
}