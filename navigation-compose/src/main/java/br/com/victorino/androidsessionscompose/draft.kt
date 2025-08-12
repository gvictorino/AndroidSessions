import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.platform.LocalContext
//import androidx.navigation3.runtime.entry
//import androidx.navigation3.runtime.entryProvider
//import androidx.navigation3.runtime.rememberNavBackStack
//import androidx.navigation3.ui.NavDisplay
//import br.com.victorino.androidsessionscompose.data.hasSeenOnboarding
//import br.com.victorino.androidsessionscompose.data.setOnboardingSeen
//import br.com.victorino.androidsessionscompose.navigation.OnboardingNavigation
//import br.com.victorino.androidsessionscompose.navigation.Routes
//import br.com.victorino.details.DetailsScreen
//import br.com.victorino.home.HomeScreen
//import kotlinx.coroutines.CoroutineScope
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.launch
//
//@Composable
//fun MyAppWithNav3(){
 // var startDestination by remember { mutableStateOf<Routes?>(null) }
//    val context = LocalContext.current
//
//    LaunchedEffect(Unit) {
//        val seen = hasSeenOnboarding(context)
//        startDestination = if (seen) Routes.Home else Routes.Onboarding
//    }
//
//    startDestination?.let { start ->
//        val rootBackStack = rememberNavBackStack(start)
//
//        NavDisplay(backStack = rootBackStack,
//            onBack = { rootBackStack.removeLastOrNull() },
//            entryProvider = entryProvider {
//                entry<Routes.Home>{
//                    HomeScreen(onNavigate = { id -> rootBackStack.add(Routes.Details(id)) })
//                }
//                entry<Routes.Details> { details ->
//                    DetailsScreen(details.id)
//                }
//
//                entry<Routes.Onboarding> {
//                    OnboardingNavigation(onFinished = {
//                        CoroutineScope(Dispatchers.IO).launch {
//                            setOnboardingSeen(context)
//                        }
//
//                        while (rootBackStack.removeLastOrNull() != null) { /* remove all */ }
//                        rootBackStack.add(Routes.Home)
//                    })
//                }
//            })
//    }
//}