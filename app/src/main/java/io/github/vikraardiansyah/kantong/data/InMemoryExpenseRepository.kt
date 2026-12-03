package io.github.vikraardiansyah.kantong.data

import io.github.vikraardiansyah.kantong.Expense

class InMemoryExpenseRepository : ExpenseRepository {
    private var expenses: List<Expense> = emptyList()
    private var nextId = 0

    override fun getAll(): List<Expense> = expenses

    override fun add(name: String, category: String, amount: Long) {
        expenses = expenses + Expense(nextId, name, category, amount)
        nextId++
    }

    override fun delete(id: Int) {
        expenses = expenses.filter { it.id != id }
    }
}