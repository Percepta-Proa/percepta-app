package com.example.front_proa_percepta.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.front_proa_percepta.R
import com.example.front_proa_percepta.data.model.EstadoPrincipal

// Cada estado tem uma ilustracao fixa do app. A foto do usuario nunca e mostrada
// nem guardada: no resultado e na comparacao (antes e depois) aparece so a ilustracao.
//
// Para trocar a arte: coloque o arquivo em res/drawable com o MESMO nome
// (ex.: estado_confianca.png) e APAGUE o .xml provisorio de mesmo nome.
//
// Estado novo: crie o valor no enum, o drawable e um ramo aqui. O compilador avisa
// se algum "when" ficar sem o ramo novo.
@DrawableRes
fun EstadoPrincipal.ilustracao(): Int = when (this) {
    EstadoPrincipal.CONFIANCA -> R.drawable.estado_confianca
    EstadoPrincipal.PROFISSIONALISMO -> R.drawable.estado_profissionalismo
    EstadoPrincipal.CRIATIVIDADE -> R.drawable.estado_criatividade
}

@Composable
fun IlustracaoEstado(
    estado: EstadoPrincipal,
    modifier: Modifier = Modifier,
    descricao: String? = null
) {
    Image(
        painter = painterResource(estado.ilustracao()),
        contentDescription = descricao,
        modifier = modifier
    )
}
