package br.com.victorino.androidsessionscompose

import android.content.Context
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import br.com.victorino.androidsessionscompose.data.hasSeenOnboarding
import br.com.victorino.androidsessionscompose.data.setOnboardingSeen

import br.com.victorino.cats_data.findCatByName
import br.com.victorino.details.DetailsScreen
import br.com.victorino.home.HomeScreen
import br.com.victorino.onboarding.FinalStepScreen
import br.com.victorino.onboarding.WelcomeScreen
import br.com.victorino.profile.ProfileHeader
import br.com.victorino.profile.ProfileScreen
import br.com.victorino.profile.ProfileStats
import br.com.victorino.user_data.user

@Composable
fun NavigationGraph(navController: NavHostController, modifier: Modifier = Modifier, applicationContext: Context?) {
    var onboardingSeen by remember { mutableStateOf<Boolean?>(null) }
    val shouldFinish = remember { mutableStateOf(false) }


    LaunchedEffect(Unit) {
        applicationContext?.let {
            onboardingSeen = hasSeenOnboarding(applicationContext)
        }
    }

    if(onboardingSeen != null){
        NavHost(navController = navController, startDestination = if(onboardingSeen == true) "home" else "onboarding_first_step", modifier = modifier) {
            this.onboardingGraph(navController, applicationContext, shouldFinish)
            composable("home") { HomeScreen(onNavigate = {  it ->
                navController.navigate("detail/$it")
                })
            }

            composable(route = "detail/{name}") { backStackEntry ->
                val name =  backStackEntry.arguments?.getString("name")
                val cat = findCatByName(name)

                cat?.let {
                    DetailsScreen(it)
                }

            }
            composable("profile") { ProfileScreen() }

            composable("search") { SearchScreen() }

        }
    }
}



fun NavGraphBuilder.onboardingGraph(
    navController: NavHostController,
    applicationContext: Context?,
    shouldFinish: MutableState<Boolean>
){

    composable("onboarding_first_step") {
            WelcomeScreen(onNext = {
                navController.navigate("onboarding_final_step")
            })
        }

        composable("onboarding_final_step") {
            if (shouldFinish.value) {
                LaunchedEffect(Unit) {
                    applicationContext?.let { setOnboardingSeen(it) }
                    navController.navigate("home") {
                        popUpTo("onboarding_first_step") { inclusive = true }
                    }
                }
            }
            FinalStepScreen(onFinish = {
               shouldFinish.value = true
            })
        }
    }



@Composable
fun SearchScreen(){
   Text("Hey")
}
