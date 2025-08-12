package br.com.victorino.uikit_bottom_nav

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun BottomNavigationBar(
    currentRoute: String?,
    onItemClick: (String) -> Unit
) {
    NavigationBar {
        bottomNavItems.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
                selected = item.route == currentRoute,
                onClick = { onItemClick(item.route) }
            )
        }
    }
}

@Composable
fun BottomNav3Bar(
    currentRoute: Routes?,
    onItemClick: (Routes) -> Unit
) {
    NavigationBar {
        bottomNav3Items.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = { onItemClick(item.route) },
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) }
            )
        }
    }
}

@Preview
@Composable
fun BottomNavPreview(){
    BottomNavigationBar("home"){

    }
}

@Preview
@Composable
fun BottomNav3Preview(){
    BottomNav3Bar(Routes.Home){

    }
}