package io.github.vikraardiansyah.kantong.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import io.github.vikraardiansyah.kantong.data.Category
import io.github.vikraardiansyah.kantong.data.Expense
import java.time.LocalDate

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val category: Category,
    val amount: Long,
    val date: Long,
)

fun ExpenseEntity.toDomain(): Expense =
    Expense(id, name, category, amount, LocalDate.ofEpochDay(date))