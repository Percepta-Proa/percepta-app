    package com.example.front_proa_percepta.ui.screens.feedback

    import android.annotation.SuppressLint
    import androidx.compose.foundation.background
    import androidx.compose.foundation.layout.Arrangement
    import androidx.compose.foundation.layout.Column
    import androidx.compose.foundation.layout.Row
    import androidx.compose.foundation.layout.fillMaxSize
    import androidx.compose.foundation.layout.padding
    import androidx.compose.foundation.layout.size
    import androidx.compose.material3.Icon
    import androidx.compose.material3.Text
    import androidx.compose.runtime.Composable
    import androidx.compose.ui.Alignment
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.graphics.Color
    import androidx.compose.ui.text.font.FontWeight
    import androidx.compose.ui.tooling.preview.Preview
    import androidx.compose.ui.unit.dp
    import androidx.compose.ui.unit.sp
    import com.example.front_proa_percepta.ui.components.Card
    import com.example.front_proa_percepta.ui.components.CardEstatisticas
    import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel
    import com.example.front_proa_percepta.ui.theme.BlueBackground
    import com.example.front_proa_percepta.ui.theme.SubTitulo
    import com.example.front_proa_percepta.ui.theme.Titulo
    import com.composables.icons.lucide.Lucide
    import com.composables.icons.lucide.PersonStanding
    import com.composables.icons.lucide.Shirt

    @Composable
    fun ResultadoScreen(
        flow: AnaliseFlowViewModel,
        onReavaliar: () -> Unit,
        onComparar: () -> Unit,
        modifier: Modifier = Modifier
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .background(BlueBackground)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .padding(8.dp)
            ){
                Text("Nav")
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .weight(1f)
                    .padding(8.dp)
            ){
                Text("Sua intenção,\n" + "mais presente.", fontSize = 30.sp, color = Titulo)
                Text("Confiante e acessível · Trabalho", fontSize = 17.sp, color = SubTitulo) //dado estatico por hora.

                CardEstatisticas(
                    porcentagem = 80,
                    Title = "Confiança",
                    Message = "A confiança é transmitida por meio da postura, do olhar e da comunicação verbal."
                )

                Card(
                    Label = "Roupa",
                    Icone = {
                        Icon(
                            imageVector = Lucide.Shirt,
                            contentDescription = "Roupa",
                            modifier = Modifier.size(15.dp)
                        )
                    },
                    Title = "Organização e clareza",
                    Message = "O caimento e os tons neutros trazem clareza. Um detalhe pessoal pode aproximar."
                )

                Card(
                    Label = "Postura",
                    Icone = {
                        Icon(
                            imageVector = Lucide.PersonStanding,
                            contentDescription = "Postura",
                            modifier = Modifier.size(15.dp),
                            tint = Color.Black.copy(alpha = 0.8f)
                        )
                    },
                    Title = "Presença com leve reserva",
                    Message = "Seu olhar está à frente. Relaxar os ombros pode deixar a expressão mais aberta."
                )

                Text("Percepções variam com o contexto. Esta leitura é orientativa, não clínica.", fontSize = 12.sp,fontWeight = FontWeight.Light)
            }

            Column() {
                Text("Footer")
            }
        }
    }

    @SuppressLint("ViewModelConstructorInComposable")
    @Preview
    @Composable
    fun ResultadoPreview() {
        ResultadoScreen(
            flow = AnaliseFlowViewModel(),
            onReavaliar = {},
            onComparar = {}
        )
    }