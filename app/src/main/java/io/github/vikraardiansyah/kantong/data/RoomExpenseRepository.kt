package io.github.vikraardiansyah.kantong.data

import io.github.vikraardiansyah.kantong.Category
import io.github.vikraardiansyah.kantong.Expense
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject

class RoomExpenseRepository @Inject constructor(private val dao: ExpenseDao) : ExpenseRepository {

    override fun getAll(): Flow<List<Expense>> =
        dao.getAll().map { entities -> entities.map { it.toDomain() } }

    override suspend fun add(name: String, category: Category, amount: Long) {
        dao.insert(
            ExpenseEntity(
                name = name,
                category = category,
                amount = amount,
                date = LocalDate.now().toEpochDay()
            )
        )
    }

    override suspend fun delete(id: Int) = dao.delete(id)

}