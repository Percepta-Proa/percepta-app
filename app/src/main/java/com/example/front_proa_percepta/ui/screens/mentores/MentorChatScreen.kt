package com.example.front_proa_percepta.ui.screens.mentores

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.automirrored.rounded.Assignment
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.material.icons.rounded.VideoCall
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

private val ChatBg = Color(0xFFF4F5FA)
private val DeepNavy = Color(0xFF0B2D4A)
private val SlateDark = Color(0xFF1E293B)
private val SlateBody = Color(0xFF334155)
private val SlateMuted = Color(0xFF64748B)
private val ActionPurple = Color(0xFF6D4FD8)
private val SoftLavender = Color(0xFFEFE9FF)
private val SoftMint = Color(0xFFB5E8D8)
private val AccentTeal = Color(0xFF2CA58D)

sealed interface ChatTimelineItem {
    val id: String

    data class TextMessage(
        override val id: String,
        val text: String,
        val isFromUser: Boolean
    ) : ChatTimelineItem

    data class CompletedCallCard(
        override val id: String,
        val title: String,
        val subtitle: String
    ) : ChatTimelineItem

    data class ProposedMissionsCard(
        override val id: String,
        val title: String,
        val missions: List<String>
    ) : ChatTimelineItem
}

data class ChatContextSummary(
    val modalityLabel: String = "Voz e vídeo",
    val situationTag: String = "Entrevista online",
    val focusTag: String = "Ritmo e postura na câmera"
)

@Composable
fun MentorChatScreen(
    mentor: Mentor,
    contextSummary: ChatContextSummary = ChatContextSummary(),
    onBackClick: () -> Unit = {},
    onMissionsAdded: (List<String>) -> Unit = {}
) {
    val coroutineScope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    val messages = remember(mentor.id) {
        mutableStateListOf<ChatTimelineItem>(
            ChatTimelineItem.TextMessage(
                id = "msg_1",
                text = "Oi, ${mentor.name.substringBefore(" ")}! Quero praticar minha fala e postura na câmera para uma entrevista online.",
                isFromUser = true
            ),
            ChatTimelineItem.TextMessage(
                id = "msg_2",
                text = "Oi! Vamos entrar em chamada de voz e vídeo para testar sua abertura na prática.",
                isFromUser = false
            ),
            ChatTimelineItem.CompletedCallCard(
                id = "call_1",
                title = "Chamada de voz e vídeo concluída",
                subtitle = "Duração: 18 min · Prática em tempo real"
            ),
            ChatTimelineItem.ProposedMissionsCard(
                id = "missions_1",
                title = "Missões propostas na reunião",
                missions = listOf(
                    "Falar em 3 blocos curtos com pausas",
                    "Manter olhar na câmera e mãos visíveis"
                )
            ),
            ChatTimelineItem.TextMessage(
                id = "msg_3",
                text = "Amei a prática! Já salvei as missões.",
                isFromUser = true
            )
        )
    }
    var missionsSaved by remember(mentor.id) { mutableStateOf(false) }
    var draftMessage by remember(mentor.id) { mutableStateOf("") }

    fun sendMessage() {
        val trimmed = draftMessage.trim()
        if (trimmed.isNotEmpty()) {
            messages.add(
                ChatTimelineItem.TextMessage(
                    id = "msg_${messages.size + 1}",
                    text = trimmed,
                    isFromUser = true
                )
            )
            draftMessage = ""
            coroutineScope.launch { listState.animateScrollToItem(messages.size) }
        }
    }

    Scaffold(
        containerColor = ChatBg,
        topBar = { MentorChatTopBar(mentor = mentor, onBackClick = onBackClick) },
        bottomBar = {
            ChatMessageInputBar(
                value = draftMessage,
                onValueChange = { draftMessage = it },
                onSendClick = ::sendMessage
            )
        }
    ) { innerPadding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "context_header") {
                SentContextCard(summary = contextSummary)
            }
            items(items = messages, key = { it.id }) { item ->
                when (item) {
                    is ChatTimelineItem.TextMessage -> ChatBubbleItem(message = item)
                    is ChatTimelineItem.CompletedCallCard -> CompletedCallItem(item = item)
                    is ChatTimelineItem.ProposedMissionsCard -> ProposedMissionsItem(
                        item = item,
                        isSaved = missionsSaved,
                        onAddMissions = {
                            if (!missionsSaved) {
                                missionsSaved = true
                                onMissionsAdded(item.missions)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun MentorChatTopBar(mentor: Mentor, onBackClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(ChatBg)
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onBackClick),
                shape = CircleShape,
                color = Color(0xFFEAECEF)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Voltar",
                        tint = SlateDark,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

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
                            .background(SoftLavender),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Person,
                            contentDescription = mentor.name,
                            tint = ActionPurple,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .size(13.dp)
                        .align(Alignment.BottomEnd)
                        .clip(CircleShape)
                        .background(Color.White)
                        .padding(1.5.dp)
                        .clip(CircleShape)
                        .background(AccentTeal)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = mentor.name,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = DeepNavy
                )
                Text(
                    text = mentor.roleDetail.substringBefore(" ·"),
                    fontSize = 12.5.sp,
                    color = SlateBody
                )
            }
        }

        HorizontalDivider(
            color = Color(0xFFE2E8F0),
            thickness = 0.8.dp
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SentContextCard(summary: ChatContextSummary) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = Color.White,
        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
        shadowElevation = 1.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(SoftLavender),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Assignment,
                            contentDescription = null,
                            tint = ActionPurple,
                            modifier = Modifier.size(17.dp)
                        )
                    }

                    Text(
                        text = "Contexto enviado",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = DeepNavy
                    )
                }

                Surface(shape = CircleShape, color = SoftMint) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Videocam,
                            contentDescription = null,
                            tint = DeepNavy,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = summary.modalityLabel,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = DeepNavy
                        )
                    }
                }
            }

            HorizontalDivider(color = Color(0xFFF1F5F9), thickness = 1.dp)

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ContextTagPill(text = summary.situationTag)
                ContextTagPill(text = summary.focusTag)
            }
        }
    }
}

@Composable
private fun ContextTagPill(text: String) {
    Surface(shape = RoundedCornerShape(10.dp), color = SoftLavender) {
        Text(
            text = text,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = DeepNavy,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}

@Composable
private fun ChatBubbleItem(message: ChatTimelineItem.TextMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isFromUser) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            modifier = Modifier.widthIn(max = 330.dp),
            shape = RoundedCornerShape(22.dp),
            color = if (message.isFromUser) ActionPurple else Color.White,
            shadowElevation = if (message.isFromUser) 0.dp else 2.dp
        ) {
            Text(
                text = message.text,
                color = if (message.isFromUser) Color.White else Color(0xFF101820),
                fontSize = 16.sp,
                lineHeight = 21.sp,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 13.dp)
            )
        }
    }
}

@Composable
private fun CompletedCallItem(item: ChatTimelineItem.CompletedCallCard) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = Color.White,
        border = BorderStroke(1.dp, Color(0xFFD8D3E7)),
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(shape = CircleShape, color = SoftLavender, modifier = Modifier.size(52.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.VideoCall,
                        contentDescription = null,
                        tint = ActionPurple,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = item.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = SlateDark
                )
                Text(text = item.subtitle, fontSize = 13.sp, color = SlateBody)
            }
        }
    }
}

@Composable
private fun ProposedMissionsItem(
    item: ChatTimelineItem.ProposedMissionsCard,
    isSaved: Boolean,
    onAddMissions: () -> Unit
) {
    var checkedMissions by remember(item.id) { mutableStateOf(emptySet<Int>()) }
    Surface(
        modifier = Modifier.fillMaxWidth(0.94f),
        shape = RoundedCornerShape(22.dp),
        color = SoftMint,
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.TrackChanges,
                    contentDescription = null,
                    tint = AccentTeal,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = item.title,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = DeepNavy
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            item.missions.forEachIndexed { index, mission ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            checkedMissions = if (index in checkedMissions) {
                                checkedMissions - index
                            } else {
                                checkedMissions + index
                            }
                        },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = index in checkedMissions,
                        onCheckedChange = { checked ->
                            checkedMissions = if (checked) checkedMissions + index
                            else checkedMissions - index
                        }
                    )
                    Text(
                        text = "${index + 1}. $mission",
                        fontSize = 14.sp,
                        lineHeight = 19.sp,
                        color = SlateDark
                    )
                }
            }
            Button(
                onClick = onAddMissions,
                enabled = !isSaved,
                shape = CircleShape,
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 7.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ActionPurple,
                    contentColor = Color.White,
                    disabledContainerColor = ActionPurple.copy(alpha = 0.75f),
                    disabledContentColor = Color.White
                )
            ) {
                if (isSaved) {
                    Icon(
                        imageVector = Icons.Rounded.Check,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                }
                Text(
                    text = if (isSaved) "Adicionadas às minhas missões" else "Adicionar às minhas missões",
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
private fun ChatMessageInputBar(
    value: String,
    onValueChange: (String) -> Unit,
    onSendClick: () -> Unit
) {
    Surface(color = Color.White, shadowElevation = 6.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                modifier = Modifier.weight(1f),
                shape = CircleShape,
                color = Color(0xFFE8EBEF)
            ) {
                BasicTextField(
                    value = value,
                    onValueChange = onValueChange,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 16.dp),
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyLarge.copy(color = SlateDark),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = KeyboardActions(onSend = { onSendClick() }),
                    decorationBox = { innerTextField ->
                        Box {
                            if (value.isEmpty()) {
                                Text(
                                    text = "Escreva uma mensagem...",
                                    color = SlateMuted,
                                    fontSize = 15.sp
                                )
                            }
                            innerTextField()
                        }
                    }
                )
            }
            IconButton(
                onClick = onSendClick,
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(ActionPurple)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.Send,
                    contentDescription = "Enviar mensagem",
                    tint = Color.White
                )
            }
        }
    }
}
