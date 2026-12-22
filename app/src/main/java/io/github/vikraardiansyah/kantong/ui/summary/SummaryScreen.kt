package io.github.vikraardiansyah.kantong.ui.summary

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.github.vikraardiansyah.kantong.data.Category
import io.github.vikraardiansyah.kantong.data.Expense
import io.github.vikraardiansyah.kantong.ui.components.MonthSelector
import io.github.vikraardiansyah.kantong.ui.theme.KantongTheme
import io.github.vikraardiansyah.kantong.ui.toRupiah
import java.time.YearMonth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SummaryScreen(
    totals: Map<Category, Long>,
    month: YearMonth,
    onBack: () -> Unit,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier, topBar = {
            TopAppBar(title = { Text("Summary") }, navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
            })
        }) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            MonthSelector(month = month, onPrevious = onPreviousMonth, onNext = onNextMonth)
            if (totals.isEmpty()) {
                Text("No expenses this month")
            } else {
                totals.forEach { (category, amount) ->
                    SummaryRow(label = category.label, amount = amount)
                }
                HorizontalDivider()
                SummaryRow(label = "Total", isLabelBold = true, amount = totals.values.sum())
            }
        }
    }
}

@Composable
private fun SummaryRow(
    label: String, amount: Long, modifier: Modifier = Modifier, isLabelBold: Boolean = false,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                label,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = if (isLabelBold) FontWeight.Bold else FontWeight.Normal
            )
        }
        Text(amount.toRupiah())
    }
}

@Preview(showBackground = true)
@Composable
private fun SummaryRowPreview() {
    KantongTheme {
        SummaryRow(label = "Food", amount = 10000L)
    }
}

@Preview(showBackground = true)
@Composable
private fun SummaryScreenPreview() {
    val expenses = listOf(
        Expense(1, "Nasi goreng", Category.FOOD, 25_000),
        Expense(2, "Nasi uduk", Category.FOOD, 10_000),
        Expense(3, "Nasi padang", Category.FOOD, 35_000),
        Expense(4, "Gojek", Category.TRANSPORT, 15_000),
        Expense(5, "Train", Category.TRANSPORT, 5_000),
    )
    val totals =
        expenses.groupBy { it.category }.mapValues { (_, items) -> items.sumOf { it.amount } }
    KantongTheme {
        SummaryScreen(totals, YearMonth.now(), {}, {}, {})
    }
}