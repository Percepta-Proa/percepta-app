    package com.example.front_proa_percepta.ui.screens.feedback

    import android.annotation.SuppressLint
    import androidx.compose.foundation.background
    import androidx.compose.foundation.layout.Arrangement
    import androidx.compose.foundation.layout.Column
    import androidx.compose.foundation.layout.Row
    import androidx.compose.foundation.layout.fillMaxHeight
    import androidx.compose.foundation.layout.fillMaxSize
    import androidx.compose.foundation.layout.fillMaxWidth
    import androidx.compose.foundation.layout.padding
    import androidx.compose.material.icons.Icons
    import androidx.compose.material.icons.filled.Checkroom
    import androidx.compose.material3.Icon
    import androidx.compose.material3.Text
    import androidx.compose.runtime.Composable
    import androidx.compose.ui.Alignment
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.graphics.Color
    import androidx.compose.ui.tooling.preview.Preview
    import androidx.compose.ui.unit.dp
    import com.example.front_proa_percepta.ui.components.Card
    import com.example.front_proa_percepta.ui.components.CardEstatisticas
    import com.example.front_proa_percepta.ui.components.TelaEmConstrucao
    import com.example.front_proa_percepta.ui.navigation.AnaliseFlowViewModel
    import com.example.front_proa_percepta.ui.theme.BlueBackground

    // Card: Feedback (parte 2). Le flow.resultado e mostra metricas e ilustracao.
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
            ){
                Text("Nav")
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier
                    .weight(1f)
            ){
                Text("Sua intenção,\n" + "mais presente.")
                Text("Confiante e acessível · Trabalho") //dado estatico por hora.

                CardEstatisticas(
                    porcentagem = 80,
                    Title = "Confiança",
                    Message = "A confiança é transmitida por meio da postura, do olhar e da comunicação verbal."
                )

                Card(
                    Label = "Roupa",
                    Icone = {
                        Icon(
                            imageVector = Icons.Default.Checkroom,
                            contentDescription = "Roupa"
                        )
                    },
                    Title = "Organização e clareza.",
                    Message = "O caimento e os tons neutros trazem clareza. Um detalhe pessoal pode aproximar."
                )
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