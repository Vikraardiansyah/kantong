package io.github.vikraardiansyah.kantong.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable

@Serializable
object ListRoute

@Serializable
object AddRoute

@Serializable
object SummaryRoute

@Composable
fun KantongNavHost(
    modifier: Modifier = Modifier,
    viewModel: KantongViewModel = viewModel()
) {
    val navController = rememberNavController()
    val state by viewModel.state.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = ListRoute,
        modifier = modifier
    ) {
        composable<ListRoute> {
            Column {
                Button(onClick = dropUnlessResumed { navController.navigate(AddRoute) }) {
                    Text("Add")
                }
                Button(onClick = dropUnlessResumed { navController.navigate(SummaryRoute) }) {
                    Text("Summary")
                }
                ExpenseContent(
                    expenses = state.expenses,
                    isLoading = state.isLoading,
                    onDelete = { id -> viewModel.delete(id) },
                )
            }
        }
        composable<AddRoute> {
            val goBack = dropUnlessResumed { navController.popBackStack() }
            Column {
                AddExpenseForm(onSave = { name, category, amount ->
                    viewModel.add(name, category, amount)
                    goBack()
                })
                Button(onClick = goBack) {
                    Text("Back")
                }
            }
        }
        composable<SummaryRoute> {
            Column {
                Text("Summary")
                Button(onClick = dropUnlessResumed { navController.popBackStack() }) {
                    Text("Back")
                }
            }
        }
    }
}
