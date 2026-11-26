package com.example.front_proa_percepta.ui.screens.mentores

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CardWhite
import com.example.front_proa_percepta.ui.theme.VerdePercepta
import com.example.front_proa_percepta.ui.theme.VerdePerceptaSecundario
import com.example.front_proa_percepta.ui.theme.BordaPercepta
import com.example.front_proa_percepta.ui.theme.FundoSelecao

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MentorDetailBottomSheet(
    mentor: Mentor,
    onDismiss: () -> Unit,
    onRequestFeedbackClick: (Mentor) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = CardWhite,
        scrimColor = CorTitulo.copy(alpha = 0.54f),
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        dragHandle = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp, start = 20.dp, end = 20.dp)
            ) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .width(40.dp)
                        .height(4.dp)
                        .clip(CircleShape)
                        .background(BordaPercepta)
                )
                Surface(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(top = 6.dp)
                        .size(32.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onDismiss),
                    shape = CircleShape,
                    color = FundoSelecao
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Fechar",
                            tint = CorTitulo,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    ) {
        MentorDetailSheetContent(
            mentor = mentor,
            onRequestFeedbackClick = { onRequestFeedbackClick(mentor) }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MentorDetailSheetContent(
    mentor: Mentor,
    onRequestFeedbackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp)
            .padding(top = 2.dp, bottom = 24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(modifier = Modifier.size(76.dp)) {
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
                            .background(BordaPercepta),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Person,
                            contentDescription = mentor.name,
                            tint = CorSubTitulo,
                            modifier = Modifier.size(36.dp)
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .align(Alignment.BottomEnd)
                        .clip(CircleShape)
                        .background(CardWhite)
                        .padding(2.dp)
                        .clip(CircleShape)
                        .background(VerdePerceptaSecundario)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = mentor.name,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = CorTitulo,
                    lineHeight = 26.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = mentor.roleDetail,
                    fontSize = 13.5.sp,
                    color = CorSubTitulo
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(shape = CircleShape, color = VerdePerceptaSecundario) {
                Text(
                    text = mentor.responseTime,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = CorTitulo,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                )
            }
            Surface(shape = CircleShape, color = FundoSelecao) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ChatBubble,
                        contentDescription = null,
                        tint = VerdePercepta,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "${mentor.feedbackCount} devolutivas",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = CorSubTitulo
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))
        Text(
            text = "Como posso te ajudar na prática:",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = CorTitulo
        )
        Spacer(modifier = Modifier.height(10.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            mentor.howICanHelp.forEach { bulletText ->
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
                    Text(
                        text = "•",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = VerdePercepta,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = bulletText,
                        fontSize = 13.5.sp,
                        lineHeight = 18.sp,
                        color = CorSubTitulo,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Contextos:",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = CorTitulo
        )
        Spacer(modifier = Modifier.height(10.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            mentor.contexts.forEach { contextLabel ->
                Surface(shape = RoundedCornerShape(10.dp), color = FundoSelecao) {
                    Text(
                        text = contextLabel,
                        fontSize = 12.5.sp,
                        color = CorSubTitulo,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onRequestFeedbackClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = VerdePercepta,
                contentColor = Color.White
            )
        ) {
            Text(
                text = "Pedir devolutiva prática",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Fotos e dados não serão compartilhados sem o\nseu consentimento.",
            fontSize = 11.5.sp,
            lineHeight = 15.sp,
            color = CorSubTitulo,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun MentorDetailSheetPreview() {
    MaterialTheme {
        MentorDetailSheetContent(
            mentor = Mentor(
                id = "preview",
                name = "Camila Andrade",
                roleAndFocus = "Estruturar sua história profissional com clareza para entrevistas.",
                category = MentorCategory.APRESENTACAO,
                roleSummary = "Especialista em RH",
                roleDetail = "Especialista em RH · Voluntária",
                responseTime = "Responde em até 24h",
                feedbackCount = 45,
                howICanHelp = listOf(
                    "Estruturar sua história profissional",
                    "Preparar respostas para entrevistas"
                ),
                contexts = listOf("Entrevistas", "Processos seletivos")
            ),
            onRequestFeedbackClick = {}
        )
    }
}
