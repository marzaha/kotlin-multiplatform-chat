package org.dev.chat

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin_multiplatform_chat.composeapp.generated.resources.Res
import kotlin_multiplatform_chat.composeapp.generated.resources.menu_contacts
import kotlin_multiplatform_chat.composeapp.generated.resources.menu_message
import kotlin_multiplatform_chat.composeapp.generated.resources.menu_mine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.dev.chat.db.AppDatabase
import org.dev.chat.db.model.ConverseModel
import org.dev.chat.preferences.appPreferences
import org.dev.chat.theme.AppColor
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource


sealed class HomePage(val route: String, val title: String, val icon: DrawableResource) {
    data object Converse : HomePage("Converse", "消息", Res.drawable.menu_message)
    data object Contacts : HomePage("Contacts", "联系人", Res.drawable.menu_contacts)
    data object Mine : HomePage("Mine", "我的", Res.drawable.menu_mine)
}

@Composable
fun MainScreen() {
    val loginState = remember { mutableStateOf(true) }
    LaunchedEffect(loginState) {
        loginState.value = appPreferences.getLoginState().first()
    }
    if (loginState.value) {
        DesktopMainNav(loginState)
    } else {
        LoginScreen(loginState)
    }
}

@Composable
fun DesktopMainNav(loginState: MutableState<Boolean>) {
    val mainMenuList = listOf(HomePage.Converse, HomePage.Contacts, HomePage.Mine)

    val selectedMenu = remember { mutableStateOf(mainMenuList.first()) }
    val selectedConverse = remember { mutableStateOf("") }
    val selectedContacts = remember { mutableStateOf("") }
    val selectedSetting = remember { mutableStateOf("UserInfo") }

    val menuRoute = selectedMenu.value.route

    Row(modifier = Modifier.fillMaxSize().background(Color.White)) {
        LazyColumn(
            modifier = Modifier.width(60.dp).fillMaxHeight().background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            itemsIndexed(items = mainMenuList) { _, menu ->
                val menuColor = if (selectedMenu.value.route == menu.route) AppColor.blue else AppColor.dark_gray
                Column(
                    modifier = Modifier.width(60.dp).height(70.dp)
                        .clickable { selectedMenu.value = menu },
                ) {
                    Image(
                        modifier = Modifier.size(46.dp).padding(top = 5.dp).align(Alignment.CenterHorizontally),
                        painter = painterResource(menu.icon),
                        contentDescription = null,
                        colorFilter = ColorFilter.tint(color = menuColor)
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                        text = menu.title,
                        fontWeight = FontWeight.Bold,
                        color = menuColor,
                        fontSize = 12.sp,
                    )
                }
            }
        }

        Column(
            modifier = Modifier.fillMaxHeight().width(250.dp)
                .background(color = Color.White, shape = RectangleShape)
                .border(border = BorderStroke(1.dp, color = AppColor.light_gray), shape = RectangleShape)
        ) {
            when (menuRoute) {
                "Converse" -> ConverseScreen(selectedConverse)
                "Contacts" -> ContactsScreen(selectedContacts)
                "Mine" -> MineScreen(selectedSetting)
            }
        }

        Box(modifier = Modifier.fillMaxSize().background(AppColor.gray_bg)) {
            val coroutineScope = rememberCoroutineScope()
            when (menuRoute) {
                "Converse" -> ChatScreen(selectedConverse.value)
                "Contacts" -> DetailScreen(selectedContacts.value) {
                    coroutineScope.launch { startChat(selectedContacts.value) }
                    selectedMenu.value = HomePage.Converse
                    selectedConverse.value = selectedContacts.value
                }

                "Mine" -> {
                    when (selectedSetting.value) {
                        "UserInfo" -> UserScreen(loginState)
                        "SafeSet" -> SafeSetScreen()
                        "SystemSet" -> SystemSetScreen()
                    }
                }
            }
        }
    }
}

suspend fun startChat(receiveID: String) {
    val converseModel = ConverseModel()
    converseModel.userID = appPreferences.getUserId().first()
    converseModel.targetID = receiveID
    converseModel.lastMessage = ""
    converseModel.lastTime = System.currentTimeMillis()
    AppDatabase.getInstance().getConverseDao().insertConverse(converseModel)
}
