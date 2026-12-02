package com.example.front_proa_percepta.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.front_proa_percepta.data.local.UserPreferences
import com.example.front_proa_percepta.ui.screens.camera.TelaCamera
import com.example.front_proa_percepta.ui.components.NavBar
import com.example.front_proa_percepta.ui.screens.PlanosScreen.PlanosScreen
import com.example.front_proa_percepta.ui.screens.evolucao.EvolucaoScreen
import com.example.front_proa_percepta.ui.screens.feedback.PlanoDeAjusteScreen
import com.example.front_proa_percepta.ui.screens.feedback.ResultadoScreen
import com.example.front_proa_percepta.ui.screens.inicial.InicialScreen
import com.example.front_proa_percepta.ui.screens.mentores.MentorChatScreen
import com.example.front_proa_percepta.ui.screens.mentores.ChatContextSummary
import com.example.front_proa_percepta.ui.screens.mentores.MentoresScreen
import com.example.front_proa_percepta.ui.screens.mentores.PrepareContextScreen
import com.example.front_proa_percepta.ui.screens.mentores.findMentorById
import com.example.front_proa_percepta.ui.screens.missoes.MissoesScreen
import com.example.front_proa_percepta.ui.screens.erroGenerico.ErroGenerico
import com.example.front_proa_percepta.ui.screens.missoes.MissoesViewModel
import com.example.front_proa_percepta.ui.screens.ofensiva.OfensivaScreen
import com.example.front_proa_percepta.ui.screens.ofensiva.OfensivaViewModel
import com.example.front_proa_percepta.ui.screens.preparacao.PreparacaoContextoObjetivoScreen
import com.example.front_proa_percepta.ui.screens.reavaliar.ComparacaoScreen
import com.example.front_proa_percepta.ui.screens.splash.SplashScreen
import kotlinx.coroutines.launch

@Composable
fun PerceptaNavHost(
    navController: NavHostController = rememberNavController(),
    onToggleTheme: () -> Unit = {}
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val backStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry.value?.destination?.route

    val primeiraVezConcluida by UserPreferences.isPrimeiraVezConcluida(context)
        .collectAsStateWithLifecycle(initialValue = false)

    val ofensivaViewModel: OfensivaViewModel = viewModel()

    Scaffold(
        bottomBar = {
            if (currentRoute?.startsWith(Rotas.MISSOES) == true || currentRoute in listOf(Rotas.INICIAL, Rotas.EVOLUCAO, Rotas.MENTORES)) {
                NavBar(navController = navController)
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Rotas.SPLASH,
            modifier = Modifier.padding(innerPadding),
            enterTransition = {
                fadeIn(animationSpec = tween(180)) +
                    slideInHorizontally(
                        animationSpec = tween(180),
                        initialOffsetX = { it / 16 }
                    )
            },
            exitTransition = {
                fadeOut(animationSpec = tween(150)) +
                    slideOutHorizontally(
                        animationSpec = tween(150),
                        targetOffsetX = { -it / 24 }
                    )
            },
            popEnterTransition = {
                fadeIn(animationSpec = tween(180)) +
                    slideInHorizontally(
                        animationSpec = tween(180),
                        initialOffsetX = { -it / 16 }
                    )
            },
            popExitTransition = {
                fadeOut(animationSpec = tween(150)) +
                    slideOutHorizontally(
                        animationSpec = tween(150),
                        targetOffsetX = { it / 24 }
                    )
            }
        ) {

            composable(Rotas.SPLASH) {
                SplashScreen(onLoading = {
                    if (!primeiraVezConcluida) {
                        navController.navigate(Rotas.GRAFO_ANALISE) {
                            popUpTo(Rotas.SPLASH) { inclusive = true }
                        }
                    } else {
                        navController.navigate(Rotas.GRAFO_PRINCIPAL) {
                            popUpTo(Rotas.SPLASH) { inclusive = true }
                        }
                    }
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

            navigation(startDestination = Rotas.PREPARACAO_PASSO1, route = Rotas.GRAFO_ANALISE) {

                composable(Rotas.PREPARACAO_PASSO1) { entry ->
                    PreparacaoContextoObjetivoScreen(
                        flow = fluxoDaAnalise(entry, navController),
                        onNext = {
                            coroutineScope.launch {
                                UserPreferences.setPrimeiraVezConcluida(context, true)
                            }
                            navController.navigate(Rotas.CAMERA)
                        },
                        onIrParaInicio = {
                            coroutineScope.launch {
                                UserPreferences.setPrimeiraVezConcluida(context, true)
                            }
                            navController.navigate(Rotas.GRAFO_PRINCIPAL) {
                                popUpTo(Rotas.GRAFO_ANALISE) { inclusive = true }
                            }
                        },
                        onVoltar = { navController.popBackStack() },
                        onToggleTheme = onToggleTheme
                    )
                }

                composable(Rotas.CAMERA) { entry ->
                    val flow = fluxoDaAnalise(entry, navController)
                    TelaCamera(
                        flow = flow,
                        onVoltar = { navController.popBackStack() },
                        onAvancar = { resultado ->
                            flow.guardarResultado(resultado)
                            flow.descartarFoto()
                            coroutineScope.launch {
                                UserPreferences.setUltimaAnaliseId(context, resultado.id)
                            }
                            navController.navigate(Rotas.RESULTADO) {
                                popUpTo(Rotas.PREPARACAO_PASSO1)
                            }
                        }
                    )
                }

                composable(
                    route = "${Rotas.RESULTADO}?analiseId={analiseId}",
                    arguments = listOf(navArgument("analiseId") {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = null
                    })
                ) { entry ->
                    val analiseId = entry.arguments?.getString("analiseId")
                    val flow = fluxoDaAnalise(entry, navController)
                    ResultadoScreen(
                        flow = flow,
                        analiseId = analiseId,
                        onReavaliar = { navController.popBackStack(Rotas.PREPARACAO_PASSO1, inclusive = false) },
                        onComparar = { navController.navigate(Rotas.COMPARACAO) },
                        onVoltar = { navController.popBackStack() },
                        onVerAjustes = { navController.navigate(Rotas.PLANO_DE_AJUSTE) },
                        onVerMissoes = {
                            val id = analiseId ?: flow.resultado.value?.id ?: ""
                            navController.navigate("${Rotas.MISSOES}?analiseId=$id")
                        }
                    )
                }

                composable(Rotas.PLANO_DE_AJUSTE) { entry ->
                    PlanoDeAjusteScreen(
                        flow = fluxoDaAnalise(entry, navController),
                        onVerEvolucao = { navController.navigate(Rotas.EVOLUCAO) },
                        onVoltar = { navController.popBackStack() }
                    )
                }

            }

            navigation(startDestination = Rotas.INICIAL, route = Rotas.GRAFO_PRINCIPAL) {
                composable(Rotas.INICIAL) {
                    InicialScreen(
                        ofensivaViewModel = ofensivaViewModel,
                        onNavegarOfensiva = { navController.navigate(Rotas.OFENSIVA) },
                        onNavegarEvolucao = { navController.navigate(Rotas.EVOLUCAO) },
                        onTrocarSituacao = { navController.navigate(Rotas.GRAFO_ANALISE) },
                        onCapturarMomento = { navController.navigate(Rotas.GRAFO_ANALISE) },
                        onNavegarPlanos = { navController.navigate(Rotas.PLANOS) },
                        onToggleTheme = onToggleTheme
                    )
                }

                composable(Rotas.COMPARACAO) { entry ->
                    ComparacaoScreen(
                        onVoltar = { navController.popBackStack() }
                    )
                }

                composable(
                    route = "${Rotas.MISSOES}?analiseId={analiseId}",
                    arguments = listOf(navArgument("analiseId") {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = null
                    })
                ) { entry ->
                    val analiseIdParam = entry.arguments?.getString("analiseId")
                    val ultimaAnaliseIdSaved by UserPreferences.getUltimaAnaliseId(context)
                        .collectAsStateWithLifecycle(initialValue = null)

                    val analiseId = when {
                        !analiseIdParam.isNullOrEmpty() -> analiseIdParam
                        else -> ultimaAnaliseIdSaved ?: ""
                    }

                    val grafo = remember(entry) { navController.getBackStackEntry(Rotas.GRAFO_PRINCIPAL) }
                    MissoesScreen(
                        flow = fluxoDaAnalise(entry, navController),
                        viewModel = viewModel<MissoesViewModel>(viewModelStoreOwner = grafo),
                        analiseId = analiseId,
                        onVoltar = {
                            if (!navController.popBackStack()) {
                                navController.navigate(Rotas.INICIAL) {
                                    popUpTo(Rotas.INICIAL) { inclusive = true }
                                }
                            }
                        },
                        onMissaoConcluida = ofensivaViewModel::registrarConclusaoHoje,
                        onContinuar = { navController.navigate(Rotas.OFENSIVA) }
                    )
                }

                composable(Rotas.OFENSIVA) {
                    OfensivaScreen(
                        viewModel = ofensivaViewModel,
                        onVoltar = { navController.popBackStack() },
                        onContinuar = { navController.navigate(Rotas.EVOLUCAO) },
                        onToggleTheme = onToggleTheme
                    )
                }

                composable(Rotas.EVOLUCAO) { entry ->
                    EvolucaoScreen(
                        flow = fluxoDaAnalise(entry, navController),
                        onVoltar = {
                            if (!navController.popBackStack()) {
                                navController.navigate(Rotas.INICIAL) {
                                    popUpTo(Rotas.INICIAL) { inclusive = true }
                                }
                            }
                        },
                        onNavegarResultado = { id ->
                            navController.navigate("${Rotas.RESULTADO}?analiseId=$id")
                        },
                        onNavegarMissoes = { id ->
                            navController.navigate("${Rotas.MISSOES}?analiseId=$id")
                        },
                        onToggleTheme = onToggleTheme
                    )
                }

                composable(Rotas.PLANOS) {
                    PlanosScreen(
                        onVoltar = {
                            if (!navController.popBackStack()) {
                                navController.navigate(Rotas.INICIAL) {
                                    popUpTo(Rotas.INICIAL) { inclusive = true }
                                }
                            }
                        },
                        onAssinarPremium = {},
                        onToggleTheme = onToggleTheme
                    )
                }

                composable(Rotas.MENTORES) {
                    MentoresScreen(
                        onBackClick = {
                            if (!navController.popBackStack()) {
                                navController.navigate(Rotas.INICIAL) {
                                    popUpTo(Rotas.INICIAL) { inclusive = true }
                                }
                            }
                        },
                        onRequestFeedbackClick = { mentor ->
                            navController.navigate("${Rotas.MENTOR_PREPARAR}/${mentor.id}")
                        },
                        onToggleTheme = onToggleTheme
                    )
                }

                composable(
                    route = "${Rotas.MENTOR_PREPARAR}/{mentorId}",
                    arguments = listOf(navArgument("mentorId") { type = NavType.StringType })
                ) { entry ->
                    val mentor = entry.arguments?.getString("mentorId")?.let(::findMentorById)
                    if (mentor != null) {
                        PrepareContextScreen(
                            mentor = mentor,
                            onBackClick = { navController.popBackStack() },
                            onSendContextClick = { summary, question ->
                                entry.savedStateHandle["mentor_initial_question"] = question
                                entry.savedStateHandle["mentor_situation"] = summary.situation
                                entry.savedStateHandle["mentor_communication_intent"] =
                                    summary.communicationIntent
                                entry.savedStateHandle["mentor_focus"] = summary.focusPoint
                                navController.navigate("${Rotas.MENTOR_CHAT}/${mentor.id}")
                            }
                        )
                    } else {
                        Text("Mentor não encontrado", color = Color(0xFF334155))
                    }
                }

                composable(
                    route = "${Rotas.MENTOR_CHAT}/{mentorId}",
                    arguments = listOf(navArgument("mentorId") { type = NavType.StringType })
                ) { entry ->
                    val mentor = entry.arguments?.getString("mentorId")?.let(::findMentorById)
                    if (mentor != null) {
                        val contextEntry = navController.previousBackStackEntry
                        MentorChatScreen(
                            mentor = mentor,
                            onBackClick = { navController.popBackStack() },
                            initialQuestion = contextEntry?.savedStateHandle?.get("mentor_initial_question"),
                            contextSummary = ChatContextSummary(
                                modalityLabel = "Contexto escrito",
                                situationTag = contextEntry?.savedStateHandle?.get("mentor_situation")
                                    ?: "Entrevista de estágio",
                                communicationIntentTag = contextEntry?.savedStateHandle
                                    ?.get("mentor_communication_intent")
                                    ?: "Explicar minhas experiências com clareza",
                                focusTag = contextEntry?.savedStateHandle?.get("mentor_focus")
                                    ?: "Organizar minhas ideias"
                            )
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

@Composable
private fun fluxoDaAnalise(
    entry: NavBackStackEntry,
    navController: NavHostController
): AnaliseFlowViewModel {
    val grafo = remember(entry) {
        try {
            navController.getBackStackEntry(Rotas.GRAFO_ANALISE)
        } catch (_: Exception) {
            entry
        }
    }
    return viewModel<AnaliseFlowViewModel>(viewModelStoreOwner = grafo)
}
