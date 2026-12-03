package io.github.vikraardiansyah.kantong.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import io.github.vikraardiansyah.kantong.Expense
import io.github.vikraardiansyah.kantong.ui.theme.KantongTheme

@Composable
fun ExpenseScreen(
    modifier: Modifier = Modifier,
    viewModel: KantongViewModel = viewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    ExpenseContent(
        expenses = state.expenses,
        isLoading = state.isLoading,
        onSave = { name, category, amount -> viewModel.add(name, category, amount) },
        onDelete = { id -> viewModel.delete(id) },
        modifier = modifier,
    )
}

@Composable
fun ExpenseContent(
    expenses: List<Expense>,
    isLoading: Boolean,
    onSave: (name: String, category: String, amount: Long) -> Unit,
    onDelete: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        AddExpenseForm(
            onSave = onSave, modifier = Modifier.padding(horizontal = 16.dp)
        )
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
private fun ExpenseScreenLoadingPreview() {
    val expenses = (1..5).map { Expense(it, "item $it", "category $it", it.toLong() * 10000) }
    KantongTheme { ExpenseContent(expenses = expenses, isLoading = true, { _, _, _ -> }, {}) }
}

@Preview(showBackground = true)
@Composable
private fun ExpenseScreenPreview() {
    val expenses = (1..5).map { Expense(it, "item $it", "category $it", it.toLong() * 10000) }
    KantongTheme { ExpenseContent(expenses = expenses, isLoading = false, { _, _, _ -> }, {}) }
}
