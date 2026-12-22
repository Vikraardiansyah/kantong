package io.github.vikraardiansyah.kantong.data

import java.time.LocalDate

data class Expense(
    val id: Int,
    val name: String,
    val category: Category,
    val amount: Long,
    val date: LocalDate = LocalDate.now()
)

