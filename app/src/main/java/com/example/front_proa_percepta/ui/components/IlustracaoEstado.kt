package com.example.front_proa_percepta.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.front_proa_percepta.R
import com.example.front_proa_percepta.data.model.EstadoPrincipal

@DrawableRes
fun EstadoPrincipal.ilustracao(): Int = when (this) {
    EstadoPrincipal.CONFIANCA -> R.drawable.estado_confianca
    EstadoPrincipal.PROFISSIONALISMO -> R.drawable.estado_profissionalismo
    EstadoPrincipal.CRIATIVIDADE -> R.drawable.estado_criatividade
    EstadoPrincipal.OUTRO -> TODO()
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
