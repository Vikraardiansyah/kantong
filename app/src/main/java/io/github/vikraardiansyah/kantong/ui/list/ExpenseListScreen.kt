package io.github.vikraardiansyah.kantong.ui.list

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import io.github.vikraardiansyah.kantong.data.Category
import io.github.vikraardiansyah.kantong.data.Expense
import io.github.vikraardiansyah.kantong.ui.components.MonthSelector
import io.github.vikraardiansyah.kantong.ui.theme.KantongTheme
import java.time.LocalDate
import java.time.YearMonth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseListScreen(
    expenses: List<Expense>,
    isLoading: Boolean,
    month: YearMonth,
    snackbarHostState: SnackbarHostState,
    onDelete: (Int) -> Unit,
    onAddClick: () -> Unit,
    onSummaryClick: () -> Unit,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Kantong") },
                actions = { TextButton(onClick = onSummaryClick) { Text("Summary") } },
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(Icons.Default.Add, contentDescription = "Add expense")
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            MonthSelector(
                month = month,
                onPrevious = onPreviousMonth,
                onNext = onNextMonth,
            )
            ExpenseContent(
                expenses = expenses,
                isLoading = isLoading,
                onDelete = onDelete
            )
        }
    }
}

@Preview
@Composable
private fun ExpenseListScreenPreview() {
    KantongTheme {
        val sample = listOf(
            Expense(0, "Nasi goreng", Category.FOOD, 25_000, LocalDate.now().minusMonths(1)),
            Expense(1, "Nasi padang", Category.FOOD, 35_000, LocalDate.now()),
            Expense(2, "Train", Category.TRANSPORT, 5_000, LocalDate.now().plusMonths(1)),
        )
        ExpenseListScreen(sample, false, YearMonth.now(), SnackbarHostState(), {}, {}, {}, {}, {})
    }
}