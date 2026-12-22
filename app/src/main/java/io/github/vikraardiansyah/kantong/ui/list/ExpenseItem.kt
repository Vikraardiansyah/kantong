package io.github.vikraardiansyah.kantong.ui.list

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.github.vikraardiansyah.kantong.data.Category
import io.github.vikraardiansyah.kantong.data.Expense
import io.github.vikraardiansyah.kantong.ui.theme.KantongTheme
import io.github.vikraardiansyah.kantong.ui.toRupiah

@Composable
fun ExpenseItem(expense: Expense, onDelete: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(expense.name, fontWeight = FontWeight.Bold)
            Text(expense.category.label, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Text(expense.amount.toRupiah())
        TextButton(onClick = onDelete) { Text("Delete") }
    }
}

@Preview(showBackground = true)
@Composable
private fun ExpenseItemPreview() {
    KantongTheme {
        ExpenseItem(Expense(1, "Nasi goreng", Category.FOOD, 25_000), {})
    }
}
