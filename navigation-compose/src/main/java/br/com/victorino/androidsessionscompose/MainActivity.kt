package br.com.victorino.androidsessionscompose

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import br.com.victorino.androidsessionscompose.ui.theme.AndroidSessionsComposeTheme
import br.com.victorino.uikit_bottom_nav.BottomNavigationBar
import br.com.victorino.uikit_bottom_nav.bottomNavItems

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidSessionsComposeTheme {
                enableEdgeToEdge()
                MyApp(applicationContext)
            }
        }
    }
}

@Composable
fun MyApp(context: Context?) {
    val navController = rememberNavController()
    val currentDestination = navController.currentBackStackEntryAsState().value?.destination?.route
    val showBottomBar = bottomNavItems.any { it.route == currentDestination }

    Scaffold(
        bottomBar = {
            if(showBottomBar){
                BottomNavigationBar(currentRoute = currentDestination) { route ->
                    navController.navigate(route) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            }

        }
    ) { innerPadding ->
         NavigationGraph(navController = navController, modifier = Modifier.padding(innerPadding), applicationContext = context)
    }
}

@Preview(showBackground = true)
@Composable
fun MyAppPreview() {
    AndroidSessionsComposeTheme {
      MyApp(null)
    }
}