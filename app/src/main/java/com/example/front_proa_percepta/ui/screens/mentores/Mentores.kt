package com.example.front_proa_percepta.ui.screens.mentores

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.composables.icons.lucide.Briefcase
import com.composables.icons.lucide.ChevronLeft
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.PersonStanding
import com.composables.icons.lucide.Speech
import com.composables.icons.lucide.Sparkles
import com.composables.icons.lucide.Trophy
import com.example.front_proa_percepta.R
import com.example.front_proa_percepta.ui.theme.FrontProaPerceptaTheme
import com.example.front_proa_percepta.ui.theme.CorFundo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CardWhite
import com.example.front_proa_percepta.ui.theme.VerdePercepta
import com.example.front_proa_percepta.ui.theme.VerdePerceptaSecundario
import com.example.front_proa_percepta.ui.theme.BordaPercepta
import com.example.front_proa_percepta.ui.theme.FundoSelecao
import com.example.front_proa_percepta.ui.theme.FundoRodape



enum class MentorCategory(
    val label: String,
    val icon: ImageVector?
) {
    TODOS("Todos", Lucide.Sparkles),
    APRESENTACAO("Apresentação\npessoal", Lucide.PersonStanding),
    PITCH("Pitch", Lucide.Briefcase),
    COMUNICACAO("Comunicação\ne oratória", Lucide.Speech)
}

data class Mentor(
    val id: String,
    val name: String,
    val roleAndFocus: String,
    val category: MentorCategory,
    val roleSummary: String,       // Texto curto exibido no card da lista
    val roleDetail: String,        // Subtítulo exibido no modal (ex: "Especialista em RH · Voluntária")
    val responseTime: String,      // Ex: "Responde em até 24h"
    val feedbackCount: Int,        // Ex: 45
    val howICanHelp: List<String>, // Lista de tópicos práticos
    val contexts: List<String>,    // Tags de contextos
    @param:DrawableRes val avatarRes: Int? = null // Opcional: R.drawable.foto_camila
)

data class MentorSection(
    val category: MentorCategory,
    val title: String,
    val mentors: List<Mentor>
)

private val mockMentorSections = listOf(
    MentorSection(
        category = MentorCategory.APRESENTACAO,
        title = "Apresentação pessoal",
        mentors = listOf(
            Mentor(
                id = "camila",
                name = "Camila Andrade",
                roleAndFocus = "Especialista em RH · Estruturar sua história profissional com clareza para entrevistas.",
                category = MentorCategory.APRESENTACAO,
                roleSummary = "Especialista em RH",
                roleDetail = "Especialista em RH · Voluntária",
                responseTime = "Responde em até 24h",
                feedbackCount = 45,
                howICanHelp = listOf(
                    "Estruturar sua história profissional",
                    "Preparar respostas para entrevistas",
                    "Destacar seus pontos fortes"
                ),
                contexts = listOf("Entrevistas", "Processos seletivos"),
                avatarRes = R.drawable.mentor_camila
            ),
            Mentor(
                id = "roberto",
                name = "Roberto Tenório",
                roleAndFocus = "Mentor de Carreira Jovem · Apresentações autênticas para dinâmicas e seleções.",
                category = MentorCategory.APRESENTACAO,
                roleSummary = "Mentor de Carreira Jovem",
                roleDetail = "Mentor de Carreira Jovem · Voluntário",
                responseTime = "Responde em até 24h",
                feedbackCount = 32,
                howICanHelp = listOf(
                    "Preparar apresentações pessoais",
                    "Participar de dinâmicas",
                    "Comunicar sua trajetória com autenticidade"
                ),
                contexts = listOf("Dinâmicas", "Seleções"),
                avatarRes = R.drawable.mentor_roberto
            ),
            Mentor(
                id = "juliana",
                name = "Juliana Ribeiro",
                roleAndFocus = "Analista de Talentos · Organiza pontos fortes para causar uma boa primeira impressão.",
                category = MentorCategory.APRESENTACAO,
                roleSummary = "Analista de Talentos",
                roleDetail = "Analista de Talentos · Voluntária",
                responseTime = "Responde em até 48h",
                feedbackCount = 28,
                howICanHelp = listOf(
                    "Identificar pontos fortes",
                    "Criar uma primeira impressão marcante",
                    "Organizar sua apresentação pessoal"
                ),
                contexts = listOf("Entrevistas", "Networking"),
                avatarRes = R.drawable.mentor_juliana
            )
        )
    ),
    MentorSection(
        category = MentorCategory.PITCH,
        title = "Pitch",
        mentors = listOf(
            Mentor(
                id = "mariana",
                name = "Mariana Costa",
                roleAndFocus = "Avaliadora de Startups · Sintetiza ideias e projetos em pitches de 1 a 3 minutos.",
                category = MentorCategory.PITCH,
                roleSummary = "Avaliadora de Startups",
                roleDetail = "Avaliadora de Startups · Voluntária",
                responseTime = "Responde em até 24h",
                feedbackCount = 51,
                howICanHelp = listOf(
                    "Estruturar pitches curtos",
                    "Sintetizar ideias e projetos",
                    "Apresentar propostas com clareza"
                ),
                contexts = listOf("Startups", "Apresentações"),
                avatarRes = R.drawable.mentor_mariana
            ),
            Mentor(
                id = "rafael",
                name = "Rafael Teixeira",
                roleAndFocus = "Product Manager · Destaca problema, solução e impacto do projeto com foco no público.",
                category = MentorCategory.PITCH,
                roleSummary = "Product Manager",
                roleDetail = "Product Manager · Voluntário",
                responseTime = "Responde em até 48h",
                feedbackCount = 37,
                howICanHelp = listOf(
                    "Definir problema e solução",
                    "Evidenciar o impacto do projeto",
                    "Adaptar o pitch ao público"
                ),
                contexts = listOf("Projetos", "Startups"),
                avatarRes = R.drawable.mentor_rafael
            ),
            Mentor(
                id = "gabriel",
                name = "Gabriel Oliveira",
                roleAndFocus = "Coordenador de Inovação · Narrativas persuasivas e estruturação visual.",
                category = MentorCategory.PITCH,
                roleSummary = "Coordenador de Inovação",
                roleDetail = "Coordenador de Inovação · Voluntário",
                responseTime = "Responde em até 24h",
                feedbackCount = 42,
                howICanHelp = listOf(
                    "Construir narrativas persuasivas",
                    "Organizar a estrutura visual",
                    "Apresentar ideias inovadoras"
                ),
                contexts = listOf("Inovação", "Apresentações"),
                avatarRes = R.drawable.mentor_gabriel
            )
        )
    ),
    MentorSection(
        category = MentorCategory.COMUNICACAO,
        title = "Comunicação e oratória",
        mentors = listOf(
            Mentor(
                id = "beatriz",
                name = "Beatriz Nogueira",
                roleAndFocus = "Fonoaudióloga · Trabalha ritmo, respiração e projeção vocal para falar com calma.",
                category = MentorCategory.COMUNICACAO,
                roleSummary = "Fonoaudióloga",
                roleDetail = "Fonoaudióloga · Voluntária",
                responseTime = "Responde em até 24h",
                feedbackCount = 63,
                howICanHelp = listOf(
                    "Trabalhar ritmo e respiração",
                    "Projetar a voz com clareza",
                    "Falar com mais calma"
                ),
                contexts = listOf("Oratória", "Apresentações"),
                avatarRes = R.drawable.mentor_beatriz
            ),
            Mentor(
                id = "tiago",
                name = "Tiago Santana",
                roleAndFocus = "Facilitador · Ajuda a controlar o nervosismo e a usar postura e gestos a favor da fala.",
                category = MentorCategory.COMUNICACAO,
                roleSummary = "Facilitador",
                roleDetail = "Facilitador · Voluntário",
                responseTime = "Responde em até 48h",
                feedbackCount = 29,
                howICanHelp = listOf(
                    "Controlar o nervosismo",
                    "Usar postura e gestos",
                    "Ganhar confiança ao falar"
                ),
                contexts = listOf("Oratória", "Conversas"),
                avatarRes = R.drawable.mentor_tiago
            ),
            Mentor(
                id = "larissa",
                name = "Larissa Nogueira",
                roleAndFocus = "Professora de Expressão Verbal · Fluidez, clareza e presença para apresentações.",
                category = MentorCategory.COMUNICACAO,
                roleSummary = "Professora de Expressão Verbal",
                roleDetail = "Professora de Expressão Verbal · Voluntária",
                responseTime = "Responde em até 24h",
                feedbackCount = 46,
                howICanHelp = listOf(
                    "Desenvolver fluidez e clareza",
                    "Fortalecer sua presença",
                    "Preparar apresentações"
                ),
                contexts = listOf("Apresentações", "Oratória"),
                avatarRes = R.drawable.mentor_larissa
            )
        )
    )
)

fun findMentorById(id: String): Mentor? =
    mockMentorSections.asSequence().flatMap { it.mentors.asSequence() }.firstOrNull { it.id == id }

@Composable
fun MentoresScreen(
    onBackClick: () -> Unit = {},
    onMentorClick: (Mentor) -> Unit = {},
    onRequestFeedbackClick: (Mentor) -> Unit = {},
    onToggleTheme: () -> Unit = {}
) {
    var selectedCategory by remember { mutableStateOf(MentorCategory.TODOS) }
    var selectedMentor by remember { mutableStateOf<Mentor?>(null) }

    val visibleSections = if (selectedCategory == MentorCategory.TODOS) {
        mockMentorSections
    } else {
        mockMentorSections.filter { it.category == selectedCategory }
    }

    Scaffold(
        containerColor = CorFundo,
        topBar = {
            MentoresTopBar(
                onBackClick = onBackClick,
                onToggleTheme = onToggleTheme
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                HeroHeaderSection()
            }

            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    WeeklyChallengeCard(
                        completedCount = 1,
                        totalCount = 3
                    )
                }
            }

            item {
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    CategoryFilterBar(
                        selectedCategory = selectedCategory,
                        onSelectCategory = { selectedCategory = it }
                    )
                }
            }

            item(key = "mentor_sections") {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    visibleSections.forEach { section ->
                        Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                            MentorCategoryBlock(
                                section = section,
                                onMentorClick = { mentor ->
                                    selectedMentor = mentor
                                    onMentorClick(mentor)
                                }
                            )
                        }
                    }

                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }

        selectedMentor?.let { mentor ->
            MentorDetailBottomSheet(
                mentor = mentor,
                onDismiss = { selectedMentor = null },
                onRequestFeedbackClick  = {
                    selectedMentor = null
                    onRequestFeedbackClick(it)
                }
            )
        }
    }
}

@Composable
private fun MentoresTopBar(
    onBackClick: () -> Unit,
    onToggleTheme: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onBackClick),
                shape = CircleShape,
                color = FundoSelecao
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Lucide.ChevronLeft,
                        contentDescription = "Voltar",
                        tint = com.example.front_proa_percepta.ui.theme.CorTitulo,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            com.example.front_proa_percepta.ui.components.CamaleaoLogo(modifier = Modifier.size(26.dp))
            Text(
                text = "PERCEPTA",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
                color = com.example.front_proa_percepta.ui.theme.CorTitulo
            )
        }

        com.example.front_proa_percepta.ui.components.ThemeToggleButton(onToggleTheme = onToggleTheme)
    }
}

@Composable
private fun HeroHeaderSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, top = 4.dp, bottom = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.58f)
                .align(Alignment.CenterStart)
        ) {
            Text(
                text = "Conecte-se com\nquem entende.",
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                lineHeight = 27.sp,
                color = CorTitulo
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Tire dúvidas, receba orientações e evolua com a ajuda de mentores e voluntários do Percepta.",
                fontSize = 12.sp,
                lineHeight = 16.sp,
                color = CorSubTitulo
            )
        }

        Image(
            painter = painterResource(id = R.mipmap.camaleao_foreground),
            contentDescription = "Mascote Camaleão Percepta",
            contentScale = ContentScale.Fit,
            alignment = Alignment.CenterEnd,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .size(165.dp)
                .graphicsLayer(
                    scaleX = 1.35f, // Ajuste o zoom aqui (ex: 1.2f, 1.35f, 1.5f)
                    scaleY = 1.35f,
                    translationX = 125f,
                    transformOrigin = TransformOrigin(1f, 0.5f) // Cresce a partir da borda direita
                )
        )
    }
}

@Composable
private fun WeeklyChallengeCard(
    completedCount: Int,
    totalCount: Int
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = CardWhite
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(CircleShape)
                            .background(FundoSelecao),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Lucide.Trophy,
                            contentDescription = null,
                            tint = VerdePercepta,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                    Text(
                        text = "DESAFIO DA SEMANA",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp,
                        color = VerdePercepta
                    )
                }

                Text(
                    text = "No seu tempo",
                    fontSize = 11.sp,
                    color = CorSubTitulo
                )
            }

            LinearProgressIndicator(
                progress = { completedCount.toFloat() / totalCount.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape),
                color = VerdePerceptaSecundario,
                trackColor = BordaPercepta
            )

            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                        append("$completedCount")
                    }
                    append(" de $totalCount conversas concluídas")
                },
                fontSize = 12.sp,
                color = CorTitulo
            )
        }
    }
}

@Composable
private fun CategoryFilterBar(
    selectedCategory: MentorCategory,
    onSelectCategory: (MentorCategory) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = CardWhite
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(6.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            MentorCategory.entries.forEach { category ->
                val isSelected = category == selectedCategory
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .height(68.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onSelectCategory(category) },
                    shape = RoundedCornerShape(16.dp),
                    color = if (isSelected) FundoSelecao else Color.Transparent,
                    border = if (isSelected) BorderStroke(1.5.dp, VerdePercepta) else null
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 4.dp, vertical = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        category.icon?.let { icon ->
                            Icon(
                                imageVector = icon,
                                contentDescription = category.label,
                                tint = VerdePercepta,
                                modifier = Modifier.size(18.dp)
                            )
                        } ?: Spacer(modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = category.label,
                            fontSize = 10.sp,
                            lineHeight = 12.sp,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                            color = if (isSelected) CorTitulo else CorSubTitulo,
                            textAlign = TextAlign.Center,
                            maxLines = 2
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MentorCategoryBlock(
    section: MentorSection,
    onMentorClick: (Mentor) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // Cabeçalho da Categoria
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(RoundedCornerShape(7.dp))
                        .background(FundoSelecao),
                    contentAlignment = Alignment.Center
                ) {
                    section.category.icon?.let { icon ->
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = VerdePercepta,
                            modifier = Modifier.size(14.dp)
                        )
                    } ?: Spacer(modifier = Modifier.size(14.dp))
                }
                Text(
                    text = section.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = CorTitulo
                )
            }

            Text(
                text = "${section.mentors.size} mentores",
                fontSize = 11.5.sp,
                color = CorSubTitulo
            )
        }

        // Lista de Mentores da Categoria
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = CardWhite
        ) {
            Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)) {
                section.mentors.forEachIndexed { index, mentor ->
                    MentorRowItem(
                        mentor = mentor,
                        onClick = { onMentorClick(mentor) }
                    )
                    if (index < section.mentors.lastIndex) {
                        HorizontalDivider(
                            color = BordaPercepta,
                            thickness = 0.8.dp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MentorRowItem(
    mentor: Mentor,
    onClick: () -> Unit
) {
    val dashColor = CorSubTitulo
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Avatar tracejado com indicador verde
        Box(modifier = Modifier.size(46.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(CorFundo)
                    .drawBehind {
                        drawCircle(
                            color = dashColor,
                            style = Stroke(
                                width = 1.4.dp.toPx(),
                                pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)
                            )
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                        mentor.avatarRes?.let { avatar ->
                            Image(
                                painter = painterResource(avatar),
                                contentDescription = mentor.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape)
                            )
                        } ?: Icon(
                            imageVector = Lucide.PersonStanding,
                            contentDescription = mentor.name,
                            tint = CorSubTitulo,
                            modifier = Modifier.size(22.dp)
                        )
            }

            Box(
                modifier = Modifier
                    .size(13.dp)
                    .align(Alignment.BottomEnd)
                    .clip(CircleShape)
                    .background(CardWhite)
                    .padding(1.5.dp)
                    .clip(CircleShape)
                    .background(VerdePerceptaSecundario)
            )
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = mentor.name,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = CorTitulo
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = mentor.roleSummary,
                fontSize = 11.5.sp,
                lineHeight = 15.sp,
                color = CorSubTitulo
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = mentor.responseTime,
                fontSize = 10.5.sp,
                color = CorSubTitulo
            )
        }
    }
}

@Preview(
    name = "Tela de Mentores",
    showBackground = true,
    showSystemUi = true,
    widthDp = 375,
    heightDp = 840
)
@Composable
private fun MentoresScreenPreview() {
    FrontProaPerceptaTheme {
        MentoresScreen()
    }
}