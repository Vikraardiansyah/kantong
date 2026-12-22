package io.github.vikraardiansyah.kantong.data

import io.github.vikraardiansyah.kantong.Category
import io.github.vikraardiansyah.kantong.Expense
import kotlinx.coroutines.flow.Flow

interface ExpenseRepository {
    fun getAll(): Flow<List<Expense>>
    suspend fun add(name: String, category: Category, amount: Long)
    suspend fun delete(id: Int)
}