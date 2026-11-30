package com.example.front_proa_percepta.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.PersonStanding
import com.composables.icons.lucide.Sparkles
import com.composables.icons.lucide.TrendingUp
import com.composables.icons.lucide.Trophy
import com.example.front_proa_percepta.data.model.NavBarItem
import com.example.front_proa_percepta.ui.components.rememberLightSelectionHaptic
import com.example.front_proa_percepta.ui.navigation.Rotas
import com.example.front_proa_percepta.ui.theme.CorSubTitulo
import com.example.front_proa_percepta.ui.theme.CorTitulo
import com.example.front_proa_percepta.ui.theme.FundoRodape
import com.example.front_proa_percepta.ui.theme.FundoSelecao

val pagesRoute = listOf(
    NavBarItem(
        route = Rotas.INICIAL,
        icon = {
            Icon(
                imageVector = Lucide.Sparkles,
                contentDescription = "Início"
            )
        },
        label = { Text("INÍCIO") }
    ),
    NavBarItem(
        route = Rotas.EVOLUCAO,
        icon = {
            Icon(
                imageVector = Lucide.TrendingUp,
                contentDescription = "Evolução"
            )
        },
        label = { Text("EVOLUÇÃO") }
    ),
    NavBarItem(
        route = Rotas.MENTORES,
        icon = {
            Icon(
                imageVector = Lucide.PersonStanding,
                contentDescription = "Mentores"
            )
        },
        label = { Text("MENTORES") }
    ),
    NavBarItem(
        route = Rotas.MISSOES,
        icon = {
            Icon(
                imageVector = Lucide.Trophy,
                contentDescription = "Missões"
            )
        },
        label = { Text("MISSÕES") }
    ),
)

@Composable
fun NavBar(
    navController: NavController? = null,
    items: List<NavBarItem> = pagesRoute
) {
    val backStackEntry = navController?.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.value?.destination?.route
    val selectionHaptic = rememberLightSelectionHaptic()

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.BottomCenter
    ) {
        NavigationBar(
            containerColor = FundoRodape,
            contentColor = CorTitulo,
            modifier = Modifier.widthIn(max = 600.dp)
        ) {
            items.forEach { item ->
                val selected = currentRoute == item.route
                NavigationBarItem(
                    selected = selected,
                    onClick = {
                        if (!selected) {
                            selectionHaptic()
                        }
                        navController?.navigate(item.route) {
                            popUpTo(Rotas.GRAFO_PRINCIPAL) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = item.icon,
                    label = item.label,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = CorTitulo,
                        selectedTextColor = CorTitulo,
                        indicatorColor = FundoSelecao,
                        unselectedIconColor = CorSubTitulo,
                        unselectedTextColor = CorSubTitulo
                    )
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NavBarPreview() {
    NavBar(
        items = pagesRoute
    )
}
