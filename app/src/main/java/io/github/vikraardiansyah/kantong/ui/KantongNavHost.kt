package io.github.vikraardiansyah.kantong.ui

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import io.github.vikraardiansyah.kantong.ui.add.AddExpenseScreen
import io.github.vikraardiansyah.kantong.ui.list.ExpenseListScreen
import io.github.vikraardiansyah.kantong.ui.summary.SummaryScreen
import kotlinx.serialization.Serializable

@Serializable
object ListRoute

@Serializable
object AddRoute

@Serializable
object SummaryRoute

@Composable
fun KantongNavHost(
    modifier: Modifier = Modifier, viewModel: KantongViewModel = hiltViewModel()
) {
    val navController = rememberNavController()
    val state by viewModel.state.collectAsStateWithLifecycle()

    NavHost(
        navController = navController, startDestination = ListRoute, modifier = modifier
    ) {
        composable<ListRoute> {
            val snackbarHostState = remember { SnackbarHostState() }
            LaunchedEffect(Unit) {
                viewModel.events.collect { message ->
                    snackbarHostState.showSnackbar(message)
                }
            }
            ExpenseListScreen(
                expenses = state.expenses,
                isLoading = state.isLoading,
                month = state.month,
                snackbarHostState = snackbarHostState,
                onDelete = { id -> viewModel.delete(id) },
                onAddClick = dropUnlessResumed { navController.navigate(AddRoute) },
                onSummaryClick = dropUnlessResumed { navController.navigate(SummaryRoute) },
                onPreviousMonth = { viewModel.previousMonth() },
                onNextMonth = { viewModel.nextMonth() }
            )
        }
        composable<AddRoute> {
            val goBack = dropUnlessResumed { navController.popBackStack() }
            AddExpenseScreen(
                onSave = { name, category, amount ->
                    viewModel.add(name, category, amount)
                    goBack()
                }, onBack = goBack
            )
        }
        composable<SummaryRoute> {
            val summary by viewModel.summary.collectAsStateWithLifecycle()
            val goBack = dropUnlessResumed { navController.popBackStack() }
            SummaryScreen(
                totals = summary,
                onBack = goBack,
                month = state.month,
                onPreviousMonth = { viewModel.previousMonth() },
                onNextMonth = { viewModel.nextMonth() }
            )
        }
    }
}
