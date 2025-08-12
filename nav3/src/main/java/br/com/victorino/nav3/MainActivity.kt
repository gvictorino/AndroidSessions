package br.com.victorino.nav3

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.rememberNavBackStack
import br.com.victorino.nav3.data.hasSeenOnboarding
import br.com.victorino.uikit_bottom_nav.Routes
import br.com.victorino.nav3.theme.AndroidSessionsComposeTheme
import br.com.victorino.uikit_bottom_nav.BottomNav3Bar
import br.com.victorino.uikit_bottom_nav.BottomNavigationBar
import br.com.victorino.uikit_bottom_nav.bottomNav3Items
import br.com.victorino.uikit_bottom_nav.bottomNavItems

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidSessionsComposeTheme {
                enableEdgeToEdge()
                MyApp(this)
            }
        }
    }
}

@Composable
fun MyApp(context: Context?) {
    val rootBackStack = rememberNavBackStack<Routes>(Routes.Home)
    val current = rootBackStack.lastOrNull()
    val currentRoute = (current as? Routes)?.key
    val showBottomBar = bottomNavItems.any { it.route == currentRoute }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                BottomNav3Bar(
                    currentRoute = current as? Routes,
                    onItemClick = { route ->
                        if (current != route) {
                            rootBackStack.add(route)
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
       // NavigationTwoPaneGraph(modifier = Modifier.padding(innerPadding),rootBackStack)
        NavigationGraph(
            modifier = Modifier.padding(innerPadding),
            rootBackStack = rootBackStack,
            context
        )
    }
}



@Preview(showBackground = true)
@Composable
fun MyAppPreview() {
    AndroidSessionsComposeTheme {
      MyApp(null)
    }
}