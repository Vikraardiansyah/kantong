package io.github.vikraardiansyah.kantong.ui.list

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import io.github.vikraardiansyah.kantong.data.Category
import io.github.vikraardiansyah.kantong.data.Expense
import io.github.vikraardiansyah.kantong.ui.theme.KantongTheme

@Composable
fun ExpenseContent(
    expenses: List<Expense>,
    isLoading: Boolean,
    onDelete: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            ExpenseList(
                expenses = expenses, onDelete = onDelete
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ExpenseContentLoadingPreview() {
    val expenses = (1..5).map { Expense(it, "item $it", Category.FOOD, it.toLong() * 10000) }
    KantongTheme { ExpenseContent(expenses = expenses, isLoading = true, {}) }
}

@Preview(showBackground = true)
@Composable
private fun ExpenseContentPreview() {
    val expenses = (1..5).map { Expense(it, "item $it", Category.FOOD, it.toLong() * 10000) }
    KantongTheme { ExpenseContent(expenses = expenses, isLoading = false, {}) }
}
