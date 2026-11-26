package com.example.front_proa_percepta.ui.screens.mentores

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.front_proa_percepta.ui.theme.CardWhite
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.FundoSelecao
import com.example.front_proa_percepta.ui.theme.LocalPerceptaColors
import com.example.front_proa_percepta.ui.theme.VerdePercepta
import com.example.front_proa_percepta.ui.theme.VerdePerceptaSecundario

data class PracticeContextSummary(
    val situation: String = "Entrevista de estágio",
    val communicationIntent: String = "Explicar minhas experiências com clareza",
    val focusPoint: String = "Organizar minhas ideias"
)

private data class DoubtSuggestion(
    val chipLabel: String,
    val defaultPrompt: String
)

@Composable
fun PrepareContextScreen(
    mentor: Mentor,
    practiceSummary: PracticeContextSummary = PracticeContextSummary(),
    onBackClick: () -> Unit = {},
    onSendContextClick: (PracticeContextSummary, String) -> Unit = { _, _ -> }
) {
    val colors = LocalPerceptaColors.current
    val suggestions = remember {
        listOf(
            DoubtSuggestion(
                chipLabel = "Como estruturar minha\nfala inicial?",
                defaultPrompt = "Vou participar de uma entrevista de estágio e quero estruturar minha fala inicial sem me perder."
            ),
            DoubtSuggestion(
                chipLabel = "Apresentação pessoal",
                defaultPrompt = "Quero organizar uma apresentação pessoal objetiva destacando meus projetos e interesses."
            )
        )
    }

    var selectedChipIndex by remember { mutableIntStateOf(0) }
    var doubtText by remember { mutableStateOf(suggestions[0].defaultPrompt) }
    var isConsentChecked by remember { mutableStateOf(true) }
    val actionColor = colors.verdePercepta
    val privacyBackground = colors.verdePerceptaSecundario.copy(alpha = 0.22f)

    Scaffold(
        containerColor = colors.fundo,
        topBar = { PrepareContextTopBar(onBackClick = onBackClick) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(top = 6.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            RecipientMentorCard(mentor = mentor)
            PracticeSummaryCard(summary = practiceSummary)

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Qual sua dúvida principal?",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = CorTitulo
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    suggestions.forEachIndexed { index, suggestion ->
                        val isSelected = index == selectedChipIndex
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .clip(CircleShape)
                                .clickable {
                                    selectedChipIndex = index
                                    doubtText = suggestion.defaultPrompt
                                },
                            shape = CircleShape,
                            color = FundoSelecao,
                            border = if (isSelected) BorderStroke(1.5.dp, actionColor) else null
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 12.dp)
                            ) {
                                Text(
                                    text = suggestion.chipLabel,
                                    fontSize = 12.sp,
                                    lineHeight = 15.sp,
                                    fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal,
                                    color = CorTitulo,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 92.dp),
                    shape = RoundedCornerShape(14.dp),
                    color = CardWhite,
                    border = BorderStroke(1.2.dp, actionColor.copy(alpha = 0.75f))
                ) {
                    Box(modifier = Modifier.padding(14.dp)) {
                        if (doubtText.isEmpty()) {
                            Text(
                                text = "Descreva brevemente o que você gostaria de testar...",
                                fontSize = 13.5.sp,
                                lineHeight = 18.sp,
                                color = CorSubTitulo
                            )
                        }
                        BasicTextField(
                            value = doubtText,
                            onValueChange = { doubtText = it },
                            textStyle = TextStyle(
                                fontSize = 13.5.sp,
                                lineHeight = 19.sp,
                                color = CorTitulo
                            ),
                            cursorBrush = SolidColor(actionColor),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .toggleable(
                        value = isConsentChecked,
                        role = Role.Checkbox,
                        onValueChange = { isConsentChecked = it }
                    )
                    .padding(vertical = 2.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Checkbox(
                    checked = isConsentChecked,
                    onCheckedChange = null,
                    modifier = Modifier.padding(top = 2.dp)
                )
                Text(
                    text = "Autorizo compartilhar o resumo da minha prática para receber a devolutiva do mentor.",
                    fontSize = 12.5.sp,
                    lineHeight = 17.sp,
                    color = CorTitulo,
                    modifier = Modifier.weight(1f)
                )
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = privacyBackground
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Lock,
                        contentDescription = null,
                        tint = CorTitulo,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "Suas fotos não são armazenadas nem enviadas.",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = CorTitulo
                    )
                }
            }

            Spacer(modifier = Modifier.height(2.dp))

            Button(
                onClick = { onSendContextClick(practiceSummary, doubtText.trim()) },
                enabled = isConsentChecked && doubtText.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = actionColor,
                    contentColor = Color.White,
                    disabledContainerColor = actionColor.copy(alpha = 0.4f),
                    disabledContentColor = Color.White.copy(alpha = 0.8f)
                )
            ) {
                Text(
                    text = "Enviar contexto e iniciar conversa",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun PrepareContextTopBar(onBackClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .background(LocalPerceptaColors.current.fundo)
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Surface(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .size(36.dp)
                .clip(CircleShape)
                .clickable(onClick = onBackClick),
            shape = CircleShape,
            color = FundoSelecao
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Voltar",
                    tint = CorTitulo,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        Text(
            text = "Preparar contexto",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = CorTitulo,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
private fun RecipientMentorCard(mentor: Mentor) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = CardWhite
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(modifier = Modifier.size(44.dp)) {
                if (mentor.avatarRes != null) {
                    Image(
                        painter = painterResource(id = mentor.avatarRes),
                        contentDescription = mentor.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape)
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape)
                            .background(FundoSelecao),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Person,
                            contentDescription = mentor.name,
                            tint = VerdePercepta,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Para: ${mentor.name}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = CorTitulo
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = mentor.roleDetail.substringBefore(" ·"),
                    fontSize = 12.sp,
                    color = VerdePerceptaSecundario
                )
            }
        }
    }
}

@Composable
private fun PracticeSummaryCard(summary: PracticeContextSummary) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = CardWhite
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Resumo da sua prática",
                    fontSize = 15.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = CorTitulo
                )
                Surface(shape = CircleShape, color = LocalPerceptaColors.current.fundoSelecao) {
                    Text(
                        text = "Automático",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = VerdePerceptaSecundario,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            SummaryAttributeBox(label = "Situação", value = summary.situation)
            SummaryAttributeBox(label = "Intenção de comunicação", value = summary.communicationIntent)
            SummaryAttributeBox(label = "Ponto de foco", value = summary.focusPoint)
        }
    }
}

@Composable
private fun SummaryAttributeBox(label: String, value: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = FundoSelecao
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(text = label, fontSize = 11.sp, color = CorSubTitulo)
            Text(
                text = value,
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Bold,
                color = CorTitulo
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 375, heightDp = 820)
@Composable
private fun PrepareContextScreenPreview() {
    MaterialTheme {
        val mentor = findMentorById("camila")
        if (mentor != null) {
            PrepareContextScreen(mentor = mentor)
        }
    }
}
