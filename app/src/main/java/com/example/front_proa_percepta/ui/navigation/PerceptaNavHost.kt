package com.example.front_proa_percepta.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.example.front_proa_percepta.ui.screens.feedback.ProcessamentoScreen
import com.example.front_proa_percepta.ui.screens.feedback.ResultadoScreen
import com.example.front_proa_percepta.ui.screens.preparacao.PreparacaoScreen
import com.example.front_proa_percepta.ui.screens.reavaliar.ComparacaoScreen
import com.example.front_proa_percepta.ui.screens.termo.TermoScreen

// Mapa do app: quem leva para quem. So mexa aqui para ligar uma tela nova.
@Composable
fun PerceptaNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Rotas.TERMO) {

        composable(Rotas.TERMO) {
            TermoScreen(
                onAceito = {
                    navController.navigate(Rotas.GRAFO_ANALISE) {
                        popUpTo(Rotas.TERMO) { inclusive = true }
                    }
                }
            )
        }

        navigation(startDestination = Rotas.PREPARACAO, route = Rotas.GRAFO_ANALISE) {

            composable(Rotas.PREPARACAO) { entry ->
                PreparacaoScreen(
                    flow = fluxoDaAnalise(entry, navController),
                    onEnviar = { navController.navigate(Rotas.PROCESSAMENTO) }
                )
            }

            composable(Rotas.PROCESSAMENTO) { entry ->
                ProcessamentoScreen(
                    flow = fluxoDaAnalise(entry, navController),
                    onConcluido = {
                        // Tira o processamento da pilha: "voltar" no resultado leva a preparacao.
                        navController.navigate(Rotas.RESULTADO) {
                            popUpTo(Rotas.PREPARACAO)
                        }
                    },
                    onVoltar = { navController.popBackStack() }
                )
            }

            composable(Rotas.RESULTADO) { entry ->
                ResultadoScreen(
                    flow = fluxoDaAnalise(entry, navController),
                    // Reavaliar volta para a preparacao, que ja tem objetivo e contexto escolhidos.
                    onReavaliar = { navController.popBackStack(Rotas.PREPARACAO, inclusive = false) },
                    onComparar = { navController.navigate(Rotas.COMPARACAO) }
                )
            }

            composable(Rotas.COMPARACAO) { entry ->
                ComparacaoScreen(
                    flow = fluxoDaAnalise(entry, navController),
                    onVoltar = { navController.popBackStack() }
                )
            }
        }
    }
}

// Pega o ViewModel que pertence ao grupo "analise" (e nao a tela atual).
// Assim todas as telas do grupo enxergam o mesmo formulario e o mesmo resultado.
@Composable
private fun fluxoDaAnalise(
    entry: NavBackStackEntry,
    navController: NavHostController
): AnaliseFlowViewModel {
    val grafo = remember(entry) { navController.getBackStackEntry(Rotas.GRAFO_ANALISE) }
    return viewModel<AnaliseFlowViewModel>(viewModelStoreOwner = grafo)
}
