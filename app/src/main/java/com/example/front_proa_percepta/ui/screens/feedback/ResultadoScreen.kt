package com.example.front_proa_percepta.ui.screens.feedback

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.composables.icons.lucide.ChevronLeft
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.PersonStanding
import com.composables.icons.lucide.Shirt
import com.example.front_proa_percepta.data.model.AjustesSugeridos
import com.example.front_proa_percepta.data.model.AlternativaInvestimento
import com.example.front_proa_percepta.data.model.EstadoPrincipal
import com.example.front_proa_percepta.data.model.Investimento
import com.example.front_proa_percepta.data.model.Metricas
import com.example.front_proa_percepta.data.model.NotasPostura
import com.example.front_proa_percepta.data.model.NotasRoupa
import com.example.front_proa_percepta.data.model.Observacoes
import com.example.front_proa_percepta.data.model.ResultadoAnalise
import com.example.front_proa_percepta.data.model.SituacaoDimensao
import com.example.front_proa_percepta.data.model.SituacaoObjetivo
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.front_proa_percepta.ui.components.Card
import com.example.front_proa_percepta.ui.components.CardEstatisticas
import com.example.front_proa_percepta.ui.components.CarregandoTela
import com.example.front_proa_percepta.ui.components.ErroTela
import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel
import com.example.front_proa_percepta.ui.theme.BordaPercepta
import com.example.front_proa_percepta.ui.theme.CardWhite
import com.example.front_proa_percepta.ui.theme.CorFundo
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.FundoRodape
import com.example.front_proa_percepta.ui.theme.VerdePercepta
import androidx.compose.runtime.LaunchedEffect

@Composable
fun ResultadoScreen(
    flow: AnaliseFlowViewModel,
    onReavaliar: () -> Unit,
    onComparar: () -> Unit,
    analiseId: String? = null,
    viewModel: ResultadoViewModel = viewModel(),
    modifier: Modifier = Modifier,
    onVoltar: () -> Unit = {},
    onVerAjustes: () -> Unit = {},
    onVerMissoes: () -> Unit = {}
) {
    val resultadoFlow by flow.resultado.collectAsState()
    val state by viewModel.state.collectAsState()

    LaunchedEffect(analiseId, resultadoFlow) {
        viewModel.carregarAnalise(analiseId, resultadoFlow)
    }

    val r = (state as? ResultadoUiState.Sucesso)?.resultado

    Scaffold(
        modifier = modifier,
        containerColor = CorFundo,
        topBar = { ResultadoNav(onVoltar = onVoltar) },
        bottomBar = {
            if (r != null && r.fotoUtilizavel) {
                ResultadoFooter(
                    onVerAjustes = onVerAjustes,
                    onVerMissoes = {
                        val idParaNavegar = r.id
                        onVerMissoes()
                    }
                )
            }
        }
    ) { innerPadding ->
        when (val uiState = state) {
            is ResultadoUiState.Carregando -> CarregandoTela()
            is ResultadoUiState.Erro -> ErroTela(
                mensagem = uiState.mensagem,
                onTentarNovamente = onReavaliar,
                modifier = Modifier.padding(innerPadding)
            )
            is ResultadoUiState.Sucesso -> {
                val res = uiState.resultado
                if (!res.fotoUtilizavel) {
                    ErroTela(
                        mensagem = res.motivoSeNao ?: "Não foi possível usar esta foto. Tente outra.",
                        onTentarNovamente = onReavaliar,
                        modifier = Modifier.padding(innerPadding)
                    )
                } else {
                    ResultadoConteudo(
                        r = res,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
private fun ResultadoConteudo(
    r: ResultadoAnalise,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
            .padding(horizontal = 24.dp, vertical = 8.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(CorFundo)
    ) {
        Text(
            "Sua intenção,\n" + "mais presente.",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = CorTitulo
        )

        r.estadoPrincipal?.let {
            Text(
                "Predomina: ${it.rotulo()}",
                fontSize = 17.sp,
                color = CorSubTitulo
            )
        }

        r.compatibilidadeContextoAlvo?.let { compat ->
            CardEstatisticas(
                porcentagem = compat.coerceIn(0, 100),
                Title = "Alinhamento com sua intenção",
                Message = "Uma referência do momento, não uma nota sobre você."
            )
        }

        r.interpretacaoContextual?.takeIf { it.isNotBlank() }?.let {
            Text(
                it,
                fontSize = 15.sp,
                lineHeight = 22.sp,
                color = CorTitulo
            )
        }

        r.metricas?.let { MetricasResumo(it) }

        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Card(
                Label = "Roupa",
                Icone = {
                    Icon(
                        imageVector = Lucide.Shirt,
                        contentDescription = "Roupa",
                        modifier = Modifier.size(15.dp)
                    )
                },
                Title = r.situacaoObjetivo?.roupa.titulo("roupa"),
                Message = r.observacoes?.roupa.comoTexto()
            )
            r.roupa?.let { n ->
                linhaNotas(
                    "Confiança" to n.confianca,
                    "Profissionalismo" to n.profissionalismo,
                    "Criatividade" to n.criatividade,
                    "Versatilidade" to n.versatilidade
                )?.let { NotasTexto(it) }
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Card(
                Label = "Postura",
                Icone = {
                    Icon(
                        imageVector = Lucide.PersonStanding,
                        contentDescription = "Postura",
                        modifier = Modifier.size(15.dp),
                        tint = CorTitulo
                    )
                },
                Title = r.situacaoObjetivo?.postura.titulo("postura"),
                Message = r.observacoes?.postura.comoTexto()
            )
            r.postura?.let { n ->
                linhaNotas(
                    "Confiança" to n.confianca,
                    "Profissionalismo" to n.profissionalismo,
                    "Criatividade" to n.criatividade
                )?.let { NotasTexto(it) }
            }
        }

        r.pontosFortes?.takeIf { it.isNotEmpty() }?.let { PontosFortes(it) }

        Text(
            "Percepções variam com o contexto. Esta leitura é orientativa, não clínica.",
            fontSize = 12.sp,
            fontWeight = FontWeight.Light
        )
    }
}

@Composable
private fun MetricasResumo(m: Metricas) {
    val linhas = listOf(
        "Profissionalismo" to m.profissionalismo,
        "Confiança" to m.confianca,
        "Criatividade" to m.criatividade,
        "Versatilidade" to m.versatilidade
    ).mapNotNull { (nome, valor) -> valor?.let { nome to it } }

    if (linhas.isEmpty()) return

    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(CardWhite)
            .border(1.dp, BordaPercepta, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Text(
            "RESUMO POR DIMENSÃO",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = CorSubTitulo
        )

        linhas.forEach { (nome, valor) ->
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(nome, fontSize = 13.sp, color = CorTitulo)
                    Text("$valor", fontSize = 13.sp, color = CorSubTitulo)
                }
                LinearProgressIndicator(
                    progress = { valor.coerceIn(0, 100) / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(CircleShape),
                    color = VerdePercepta,
                    trackColor = BordaPercepta
                )
            }
        }
    }
}

@Composable
private fun NotasTexto(texto: String) {
    Text(
        texto,
        fontSize = 12.sp,
        color = CorSubTitulo,
        modifier = Modifier.padding(horizontal = 4.dp)
    )
}

@Composable
private fun PontosFortes(itens: List<String>) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            "O QUE JÁ FUNCIONA",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = CorSubTitulo
        )
        itens.forEach {
            Text(
                "• $it",
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = CorTitulo
            )
        }
    }
}

private fun EstadoPrincipal.rotulo(): String = when (this) {
    EstadoPrincipal.CONFIANCA -> "Confiança"
    EstadoPrincipal.PROFISSIONALISMO -> "Profissionalismo"
    EstadoPrincipal.CRIATIVIDADE -> "Criatividade"
    EstadoPrincipal.OUTRO -> "Outra dimensão"
}

private fun SituacaoDimensao?.titulo(item: String): String = when (this) {
    SituacaoDimensao.LONGE -> "Ainda distante da sua intenção"
    SituacaoDimensao.A_CAMINHO -> "A caminho da sua intenção"
    SituacaoDimensao.PERTO -> "Perto da sua intenção"
    SituacaoDimensao.ATINGIDO -> "Alinhado com a sua intenção"
    null -> "Observações sobre a $item"
}

private fun List<String>?.comoTexto(): String =
    if (isNullOrEmpty()) "Sem observações para este item."
    else joinToString("\n") { "• $it" }

private fun linhaNotas(vararg notas: Pair<String, Int?>): String? =
    notas
        .filter { it.second != null }
        .joinToString(" · ") { "${it.first} ${it.second}" }
        .ifEmpty { null }

@Composable
fun ResultadoNav(
    onVoltar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(CorFundo)
            .statusBarsPadding()
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .size(32.dp)
                .clip(CircleShape)
                .background(CorFundo)
                .clickable { onVoltar() }
        ) {
            Icon(
                imageVector = Lucide.ChevronLeft,
                contentDescription = "Voltar",
                modifier = Modifier.size(18.dp),
                tint = CorTitulo
            )
        }

        Text(
            "Sua leitura",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = CorTitulo,
            modifier = Modifier.align(Alignment.Center)
        )

    }
}

@Composable
fun ResultadoFooter(
    onVerAjustes: () -> Unit,
    onVerMissoes: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
            .fillMaxWidth()
            .background(FundoRodape)
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        Button(
            onClick = onVerAjustes,
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = VerdePercepta,
                contentColor = com.example.front_proa_percepta.ui.theme.CardWhite
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text("Ver meus ajustes", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = com.example.front_proa_percepta.ui.theme.CardWhite)
        }
        Text(
            "Ver minhas missões",
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = VerdePercepta,
            modifier = Modifier.clickable { onVerMissoes() }
        )
    }
}

private val resultadoExemplo = ResultadoAnalise(
    id = "an_001",
    idUsuario = "usr_001",
    fotoUtilizavel = true,
    motivoSeNao = null,
    compatibilidadeContextoAlvo = 78,
    metricas = Metricas(
        profissionalismo = 47,
        confianca = 65,
        criatividade = 55,
        versatilidade = 75
    ),
    roupa = NotasRoupa(confianca = 70, profissionalismo = 60, criatividade = 55, versatilidade = 75),
    postura = NotasPostura(confianca = 60, profissionalismo = 35, criatividade = null),
    observacoes = Observacoes(
        roupa = listOf("Tons neutros e bom caimento."),
        postura = listOf("Olhar à frente.", "Ombros levemente elevados.")
    ),
    interpretacaoContextual = "Para um ambiente de trabalho, a leitura transmite clareza e acessibilidade.",
    pontosFortes = listOf("Tons neutros", "Olhar firme"),
    ajustesSugeridos = AjustesSugeridos(
        roupa = listOf("Traga um detalhe pessoal."),
        postura = listOf("Relaxe os ombros.")
    ),
    investimento = Investimento(
        semCusto = AlternativaInvestimento("Dobre as mangas da camisa.", "alta"),
        baixoCusto = AlternativaInvestimento("Um acessório discreto.", "media")
    ),
    estadoPrincipal = EstadoPrincipal.CONFIANCA,
    situacaoObjetivo = SituacaoObjetivo(
        roupa = SituacaoDimensao.A_CAMINHO,
        postura = SituacaoDimensao.PERTO
    )
)

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun ResultadoPreview() {
    val flow = remember {
        AnaliseFlowViewModel().apply { guardarResultado(resultadoExemplo) }
    }
    ResultadoScreen(
        flow = flow,
        onReavaliar = {},
        onComparar = {}
    )
}