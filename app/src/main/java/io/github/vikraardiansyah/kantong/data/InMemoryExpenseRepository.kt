package io.github.vikraardiansyah.kantong.data

import io.github.vikraardiansyah.kantong.Category
import io.github.vikraardiansyah.kantong.Expense
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class InMemoryExpenseRepository : ExpenseRepository {
    private val _expenses = MutableStateFlow<List<Expense>>(emptyList())
    private var nextId = 0

    override fun getAll(): Flow<List<Expense>> = _expenses.asStateFlow()

    override fun add(name: String, category: Category, amount: Long) {
        _expenses.update { e -> e + Expense(nextId, name, category, amount) }
        nextId++
    }

    override fun delete(id: Int) {
        _expenses.update { e -> e.filter { it.id != id } }
    }
}