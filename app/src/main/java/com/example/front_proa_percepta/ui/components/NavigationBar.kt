package com.example.front_proa_percepta.ui.components

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.front_proa_percepta.data.model.NavBarItem
import com.example.front_proa_percepta.ui.navigation.Rotas

val pagesRoute = listOf(
    NavBarItem(
        route = Rotas.INICIAL,
        icon = {
            Text("⌂", fontSize = 22.sp)
        },
        label = { Text("INICIAL") }
    ),
    NavBarItem(
        route = Rotas.OFENSIVA,
        icon = {
            Text("🔥", fontSize = 22.sp)
        },
        label = { Text("OFENSIVA") }
    ),
    NavBarItem(
        route = Rotas.EVOLUCAO,
        icon = {
            Text("◉", fontSize = 22.sp)
        },
        label = { Text("EVOLUCAO") }
    ),
)
@Composable
fun NavBar(
    navController: NavController? = null,
    items: List<NavBarItem> = pagesRoute
) {
    val backStackEntry = navController?.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.value?.destination?.route

    NavigationBar(){
        items.forEach {item ->
            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = { navController?.navigate(item.route) {
                    launchSingleTop = true
                    restoreState = true
                } },
                icon = item.icon,
                label = item.label
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NavBarPreview(){
    NavBar(
        items = pagesRoute
    )
}