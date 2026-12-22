package io.github.vikraardiansyah.kantong.ui.add

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.github.vikraardiansyah.kantong.data.Category
import io.github.vikraardiansyah.kantong.ui.theme.KantongTheme

@Composable
fun AddExpenseForm(
    onSave: (name: String, category: Category, amount: Long) -> Unit,
    modifier: Modifier = Modifier
) {
    var name by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf<Category?>(null) }
    var amountText by rememberSaveable { mutableStateOf("") }
    val isAmountInvalid = amountText.isNotBlank() && (amountText.toLongOrNull() ?: 0) <= 0
    val isValid =
        name.isNotBlank() && category != null && amountText.isNotBlank() && !isAmountInvalid

    Column(modifier = modifier) {
        OutlinedTextField(label = { Text("Name") }, value = name, onValueChange = { name = it })
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Category.entries.forEach {
                FilterChip(
                    selected = it == category,
                    onClick = { category = it },
                    label = { Text(it.label) },
                )
            }
        }
        OutlinedTextField(
            value = amountText,
            onValueChange = { amountText = it },
            label = { Text("Amount") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            isError = isAmountInvalid
        )
        Button(onClick = {
            amountText.toLongOrNull()?.let {
                category?.let { selected -> onSave(name, selected, it) }
                name = ""
                category = null
                amountText = ""
            }
        }, enabled = isValid) {
            Text("Save")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AddExpenseFormPreview() {
    KantongTheme {
        AddExpenseForm(onSave = { _, _, _ -> })
    }
}