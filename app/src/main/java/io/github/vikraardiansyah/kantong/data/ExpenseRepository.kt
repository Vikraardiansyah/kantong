package io.github.vikraardiansyah.kantong.data

import io.github.vikraardiansyah.kantong.Expense

interface ExpenseRepository {
    fun getAll(): List<Expense>
    fun add(name: String, category: String, amount: Long)
    fun delete(id: Int)
}