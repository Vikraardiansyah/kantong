package io.github.vikraardiansyah.kantong.data

import io.github.vikraardiansyah.kantong.Category
import io.github.vikraardiansyah.kantong.Expense

interface ExpenseRepository {
    fun getAll(): List<Expense>
    fun add(name: String, category: Category, amount: Long)
    fun delete(id: Int)
}