package org.dev.chat

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import kotlin_multiplatform_chat.composeapp.generated.resources.Res
import kotlin_multiplatform_chat.composeapp.generated.resources.menu_contacts
import kotlin_multiplatform_chat.composeapp.generated.resources.menu_message
import kotlin_multiplatform_chat.composeapp.generated.resources.menu_mine
import org.dev.chat.preferences.appPreferences
import org.dev.chat.theme.AppColor
import kotlinx.coroutines.flow.first
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource


sealed class HomePage(val route: String, val title: String, val icon: DrawableResource) {
    data object Message : HomePage("Converse", "消息", Res.drawable.menu_message)
    data object Contacts : HomePage("Contacts", "联系人", Res.drawable.menu_contacts)
    data object Mine : HomePage("Mine", "我的", Res.drawable.menu_mine)
}

val homePageNav = listOf(HomePage.Message, HomePage.Contacts, HomePage.Mine)

@Composable
fun MainScreen() {
    val loginState = remember { mutableStateOf(true) }
    LaunchedEffect(loginState) {
        loginState.value = appPreferences.getLoginState().first()
    }
    if (loginState.value) {
        AndroidMainNav(loginState)
    } else {
        LoginScreen(loginState)
    }
}

@Composable
fun AndroidMainNav(loginState: MutableState<Boolean>) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    Scaffold(
        bottomBar = {
            when (val currentDestination = navBackStackEntry?.destination?.route) {
                HomePage.Message.route, HomePage.Contacts.route, HomePage.Mine.route -> {
                    BottomNavigation(backgroundColor = AppColor.white, elevation = 5.dp) {
                        homePageNav.forEach { homePage ->
                            BottomNavigationItem(
                                icon = {
                                    Icon(
                                        modifier = Modifier.size(30.dp),
                                        painter = painterResource(homePage.icon),
                                        contentDescription = null
                                    )
                                },
                                label = { Text(text = homePage.title) },
                                selected = currentDestination == homePage.route,
                                selectedContentColor = AppColor.blue,
                                unselectedContentColor = AppColor.dark_gray,
                                onClick = {
                                    navController.navigate(homePage.route) {
                                        popUpTo(navController.graph.findStartDestination().route!!) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            modifier = Modifier.padding(paddingValues),
            navController = navController,
            startDestination = HomePage.Message.route
        ) {
            composable(HomePage.Message.route) { ConverseScreen(navController) }
            composable(HomePage.Contacts.route) {
                ContactsScreen {
                    navController.navigate("DetailScreen/${it.userId}")
                }
            }
            composable(HomePage.Mine.route) { MineScreen(navController) }

            composable("UserScreen") { UserScreen(loginState, navController) }
            composable("SafeSetScreen") { SafeSetScreen(navController) }
            composable("SystemSetScreen") { SystemSetScreen(navController) }
            composable("DetailScreen/{userId}") {
                val userId = it.arguments!!.getString("userId")!!
                DetailScreen(userId, navController)
            }
            composable("ChatScreen/{targetId}") {
                val targetId = it.arguments!!.getString("targetId")!!
                ChatScreen(targetId, navController)
            }
        }
    }
}