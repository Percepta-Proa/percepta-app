package com.example.front_proa_percepta.ui.navigation

import android.util.Log
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.example.front_proa_percepta.ui.components.NavBar
import com.example.front_proa_percepta.ui.screens.erroGenerico.ErroGenerico
import com.example.front_proa_percepta.ui.screens.feedback.PlanoDeAjusteScreen
import com.example.front_proa_percepta.ui.screens.feedback.ProcessamentoScreen
import com.example.front_proa_percepta.ui.screens.feedback.ResultadoScreen
import com.example.front_proa_percepta.ui.screens.evolucao.EvolucaoScreen
import com.example.front_proa_percepta.ui.screens.inicial.InicialScreen
import com.example.front_proa_percepta.ui.screens.mentores.MentoresScreen
import com.example.front_proa_percepta.ui.screens.mentores.MentorChatScreen
import com.example.front_proa_percepta.ui.screens.mentores.findMentorById
import com.example.front_proa_percepta.ui.screens.missoes.MissoesScreen
import com.example.front_proa_percepta.ui.screens.missoes.MissoesViewModel
import com.example.front_proa_percepta.ui.screens.ofensiva.OfensivaScreen
import com.example.front_proa_percepta.ui.screens.ofensiva.OfensivaViewModel
import com.example.front_proa_percepta.ui.screens.preparacao.PreparacaoContextoObjetivoScreen
import com.example.front_proa_percepta.ui.screens.preparacao.PreparacaoFotoScreen
import com.example.front_proa_percepta.ui.screens.reavaliar.ComparacaoScreen
import com.example.front_proa_percepta.ui.screens.splash.SplashScreen
import com.example.front_proa_percepta.ui.screens.termo.TermoScreen

// Mapa do app: quem leva para quem. So mexa aqui para ligar uma tela nova.
@Composable
fun PerceptaNavHost(navController: NavHostController = rememberNavController()) {
    val backStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry.value?.destination?.route

    // ViewModel da ofensiva no nivel do app: Missoes registra, Ofensiva exibe, os dois usam o mesmo objeto.
    val ofensivaViewModel: OfensivaViewModel = viewModel()

    Scaffold(
        bottomBar = {
            if(currentRoute in listOf(Rotas.INICIAL, Rotas.EVOLUCAO, Rotas.MENTORES)) {
                NavBar(navController = navController)
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Rotas.SPLASH,
            modifier = Modifier.padding(innerPadding),
            enterTransition = { fadeIn(animationSpec = tween(250)) + slideInHorizontally(animationSpec = tween(250), initialOffsetX = { 250 }) },
            exitTransition = { fadeOut(animationSpec = tween(200)) },
            popEnterTransition = { fadeIn(animationSpec = tween(250)) },
            popExitTransition = { fadeOut(animationSpec = tween(200)) + slideOutHorizontally(animationSpec = tween(200), targetOffsetX = { 250 }) }
        ) {

            composable(Rotas.SPLASH) {
                SplashScreen(onLoading = {
                    navController.navigate(Rotas.GRAFO_ANALISE)
                })
            }
            composable(Rotas.ERRO) {
                ErroGenerico(
                    onTentarNovamente = { navController.popBackStack() },
                    onVoltarInicio = {
                        navController.navigate(Rotas.INICIAL) {
                            popUpTo(navController.graph.id) { inclusive = true }
                        }
                    }
                )
            }
//            composable(Rotas.TERMO) {
//                TermoScreen(
//                    onContinue = {
//                        navController.navigate(Rotas.GRAFO_ANALISE)
//                    }
//                )
//            }

            navigation(startDestination = Rotas.PREPARACAO_PASSO1, route = Rotas.GRAFO_ANALISE) {

                composable(Rotas.PREPARACAO_PASSO1) { entry ->
                    PreparacaoContextoObjetivoScreen(
                        flow = fluxoDaAnalise(entry, navController),
                        onNext = { navController.navigate(Rotas.PREPARACAO_PASSO2) },
                        onVoltar = { navController.popBackStack() },
                        onErroInesperado = { navController.navigate(Rotas.ERRO) }
                    )
                }
//
                composable(Rotas.PREPARACAO_PASSO2) { entry ->
                    PreparacaoFotoScreen(
                        flow = fluxoDaAnalise(entry, navController),
                        onEnviar = { navController.navigate(Rotas.CAMERA) },
                        onVoltar = { navController.popBackStack() }
                    )
                }

                composable(Rotas.CAMERA) {
                    com.exemplo.cameraxdemo.apresentacao.TelaCamera(
                        onVoltar = { navController.popBackStack() },
                        onAvancar = { navController.navigate(Rotas.PROCESSAMENTO) }
                    )
                }

                composable(Rotas.PROCESSAMENTO) { entry ->
                    ProcessamentoScreen(
                        flow = fluxoDaAnalise(entry, navController),
                        onConcluido = {
                            // Tira o processamento da pilha: "voltar" no resultado leva a preparacao.
                            navController.navigate(Rotas.RESULTADO) {
                                popUpTo(Rotas.PREPARACAO_PASSO1)
                            }
                        },
                    )
                }

                composable(Rotas.RESULTADO) { entry ->
                    ResultadoScreen(
                        flow = fluxoDaAnalise(entry, navController),
                        // Reavaliar volta para a preparacao, que ja tem objetivo e contexto escolhidos.
                        onReavaliar = { navController.popBackStack(Rotas.PREPARACAO_PASSO1, inclusive = false) },
                        onComparar = { navController.navigate(Rotas.COMPARACAO) },
                        onVoltar = { navController.popBackStack() },
                        onVerAjustes = { navController.navigate(Rotas.PLANO_DE_AJUSTE) },
                        onVerMissoes = { navController.navigate(Rotas.MISSOES) }
                    )
                }

                composable(Rotas.MISSOES) { entry ->
                    // ViewModel das missoes no mesmo grafo "analise": as missoes concluidas nao se perdem ao voltar.
                    val grafo = remember(entry) { navController.getBackStackEntry(Rotas.GRAFO_ANALISE) }
                    MissoesScreen(
                        flow = fluxoDaAnalise(entry, navController),
                        viewModel = viewModel<MissoesViewModel>(viewModelStoreOwner = grafo),
                        onVoltar = { navController.popBackStack() },
                        onMissaoConcluida = ofensivaViewModel::registrarConclusaoHoje,
                        onContinuar = { navController.navigate(Rotas.OFENSIVA) }
                    )
                }

                composable(Rotas.PLANO_DE_AJUSTE) {entry ->
                    PlanoDeAjusteScreen(
                        flow = fluxoDaAnalise(entry, navController),
                        onVerEvolucao = { navController.navigate(Rotas.EVOLUCAO) },
                        onVoltar = { navController.popBackStack() }
                    )
                }

            }
            navigation(startDestination = Rotas.INICIAL, route = Rotas.GRAFO_PRINCIPAL) {
                composable(Rotas.INICIAL){
                    InicialScreen(
                        ofensivaViewModel = ofensivaViewModel,
                        onNavegarOfensiva = { navController.navigate(Rotas.OFENSIVA) },
                        onNavegarEvolucao = { navController.navigate(Rotas.EVOLUCAO) },
                        onTrocarSituacao = { /* espaco livre para implementar algo depois */ },
                        onCapturarMomento = { /* espaco livre para adicionar algum caminho dps */ }
                    )
                }

                composable(Rotas.COMPARACAO) { entry ->
                    ComparacaoScreen(
                        onVoltar = { navController.popBackStack() }
                    )
                }

                composable(Rotas.OFENSIVA) {
                    OfensivaScreen(
                        viewModel = ofensivaViewModel,
                        onVoltar = { navController.popBackStack() },
                        onContinuar = { navController.navigate(Rotas.EVOLUCAO) }
                    )
                }

                composable(Rotas.EVOLUCAO) { entry ->
                    EvolucaoScreen(
                        onVoltar = { navController.popBackStack() }
                    )
                }

                composable(Rotas.MENTORES) {
                    MentoresScreen(
                        onBackClick = { navController.popBackStack() },
                        onRequestFeedbackClick = { mentor ->
                            navController.navigate("${Rotas.MENTOR_CHAT}/${mentor.id}")
                        }
                    )
                }

                composable(
                    route = "${Rotas.MENTOR_CHAT}/{mentorId}",
                    arguments = listOf(navArgument("mentorId") { type = NavType.StringType })
                ) { entry ->
                    val mentor = entry.arguments?.getString("mentorId")?.let(::findMentorById)
                    if (mentor != null) {
                        MentorChatScreen(
                            mentor = mentor,
                            onBackClick = { navController.popBackStack() }
                        )
                    } else {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text("Mentor não encontrado", color = Color(0xFF334155))
                                Button(onClick = { navController.popBackStack() }) {
                                    Text("Voltar")
                                }
                            }
                        }
                    }
                }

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