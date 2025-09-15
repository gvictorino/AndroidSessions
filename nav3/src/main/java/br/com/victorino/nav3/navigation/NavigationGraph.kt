package br.com.victorino.nav3.navigation

import android.content.Context
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import br.com.victorino.cats_data.catBreeds
import br.com.victorino.cats_data.findCatByName
import br.com.victorino.details.DetailsScreen
import br.com.victorino.home.HomeScreen
import br.com.victorino.nav3.data.hasSeenOnboarding
import br.com.victorino.nav3.data.setOnboardingSeen
import br.com.victorino.onboarding.FinalStepScreen
import br.com.victorino.onboarding.WelcomeScreen
import br.com.victorino.uikit_bottom_nav.Routes
import br.com.victorino.profile.ProfileScreen
import br.com.victorino.uikit_bottom_nav.OnboardingStep
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun NavigationGraph(modifier: Modifier = Modifier, rootBackStack: NavBackStack, context: Context?) {
    var onboardingSeen by remember { mutableStateOf<Boolean?>(null) }

    LaunchedEffect(Unit) {
        context?.let {
            onboardingSeen = hasSeenOnboarding(it)
            if (onboardingSeen == true) {
                rootBackStack.add(Routes.Home)
            } else {
                rootBackStack.add(Routes.Onboarding)
            }
        }
    }

    if (onboardingSeen != null) {
        NavDisplay(
            modifier = modifier,
            backStack = rootBackStack,
            onBack = { rootBackStack.removeLastOrNull() },
            entryProvider = entryProvider {
                entry<Routes.Onboarding> {
                    OnboardingNavigation(onFinished = {
                        // Marca onboarding como concluído em background
                        CoroutineScope(Dispatchers.IO).launch {
                            context?.let { setOnboardingSeen(it) }
                        }

                        // Limpa rootBackStack sem deixá-lo vazio em momento nenhum
                        while (rootBackStack.removeLastOrNull() != null) { }

                        // Coloca a tela inicial como única na stack
                        rootBackStack.add(Routes.Home)
                    })
                }

                entry<Routes.Home> {
                    HomeScreen(onNavigate = { id ->
                        rootBackStack.add(Routes.Details(id))
                    })
                }

                entry<Routes.Details> { details ->
                    val cat = findCatByName(details.name)
                    cat?.let { DetailsScreen(it) }
                }

                entry<Routes.Profile> {
                    ProfileScreen()
                }

                entry<Routes.Search> {
                    SearchScreen()
                }
            },
            transitionSpec = {
                slideInHorizontally(initialOffsetX = { it }) togetherWith
                        slideOutHorizontally(targetOffsetX = { -it })
            },
            popTransitionSpec = {
                slideInHorizontally(initialOffsetX = { -it }) togetherWith
                        slideOutHorizontally(targetOffsetX = { it })
            },
            predictivePopTransitionSpec = {
                slideInHorizontally(initialOffsetX = { -it }) togetherWith
                        slideOutHorizontally(targetOffsetX = { it })
            }
        )
    }
}


@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun NavigationTwoPaneGraph(modifier: Modifier = Modifier, rootBackStack: NavBackStack){
    val listDetailStrategy = rememberListDetailSceneStrategy<NavKey>()

    NavDisplay(modifier = modifier, backStack = rootBackStack,
        onBack = { keysToRemove -> repeat(keysToRemove) { rootBackStack.removeLastOrNull() } },
        sceneStrategy = listDetailStrategy,
        entryProvider = entryProvider {
            entry<Routes.Home>(metadata = ListDetailSceneStrategy.listPane(
                detailPlaceholder = {
                    DetailsScreen(catBreeds.first())
                }
            )){

                HomeScreen(onNavigate = { id -> rootBackStack.add(Routes.Details(id)) })
            }

            entry<Routes.Details>(metadata =  ListDetailSceneStrategy.detailPane()) { details ->
                val cat =  findCatByName(details.name)
                cat?.let { DetailsScreen(cat) }

            }
        },
        transitionSpec = {
            slideInHorizontally(initialOffsetX = { it }) togetherWith
                    slideOutHorizontally(targetOffsetX = {-it})
        },
        popTransitionSpec = {
            slideInHorizontally(initialOffsetX = { -it }) togetherWith
                    slideOutHorizontally(targetOffsetX = {it})
        },
        predictivePopTransitionSpec = {
            slideInHorizontally(initialOffsetX = { -it }) togetherWith
                    slideOutHorizontally(targetOffsetX = {it})
        })
}

@Composable
fun OnboardingNavigation(onFinished : () -> Unit) {
    val onboardingBackStack = rememberNavBackStack<OnboardingStep>(OnboardingStep.Welcome)
    NavDisplay(
        backStack = onboardingBackStack,
        onBack = { onboardingBackStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<OnboardingStep.Welcome> {
                WelcomeScreen(onNext = {
                    onboardingBackStack.add(OnboardingStep.Done)
                })
            }
            entry<OnboardingStep.Done> {
                FinalStepScreen(onFinish = {
                    onFinished()
                })
            }
        },
        transitionSpec = {
            slideInHorizontally(initialOffsetX = { it }) togetherWith
                    slideOutHorizontally(targetOffsetX = { -it })
        },
        popTransitionSpec = {
            slideInHorizontally(initialOffsetX = { -it }) togetherWith
                    slideOutHorizontally(targetOffsetX = { it })
        }
    )
}

@Composable
fun SearchScreen(){
    Text("Hey")
}
