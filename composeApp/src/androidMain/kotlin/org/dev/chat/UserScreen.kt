package org.dev.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlin_multiplatform_chat.composeapp.generated.resources.Res
import kotlin_multiplatform_chat.composeapp.generated.resources.title_back
import coil3.compose.AsyncImage
import org.dev.chat.preferences.appPreferences
import org.dev.chat.theme.AppColor
import org.dev.chat.utils.ContactsData
import org.dev.chat.utils.ContactsModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource

@Composable
fun UserScreen(loginState: MutableState<Boolean>, navController: NavController) {
    val coroutineScope = rememberCoroutineScope()
    val userInfo = remember { mutableStateOf(ContactsModel()) }
    LaunchedEffect(userInfo) {
        val userId = appPreferences.getUserId().first()
        userInfo.value = ContactsData.getContactsById(userId)
    }

    Column(modifier = Modifier.background(AppColor.gray_bg).fillMaxSize()) {
        TopAppBar(
            modifier = Modifier.fillMaxWidth().align(Alignment.CenterHorizontally),
            contentColor = AppColor.white,
            backgroundColor = AppColor.blue,
            title = {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "个人信息",
                    textAlign = TextAlign.Center,
                )
            },
            navigationIcon = {
                IconButton(
                    onClick = { navController.popBackStack() }) {
                    Icon(
                        painter = painterResource(Res.drawable.title_back),
                        contentDescription = "",
                        tint = AppColor.white,
                        modifier = Modifier.size(34.dp).padding(2.dp)
                    )
                }
            },
            // actions = {
            //     IconButton(
            //         modifier = Modifier.weight(1f),
            //         onClick = { }
            //     ) {
            //         Icon(
            //             painter = painterResource(Res.drawable.title_more),
            //             contentDescription = "",
            //             tint = AppColor.white,
            //             modifier = Modifier.size(34.dp).padding(4.dp)
            //         )
            //     }
            // }
        )
        Column(modifier = Modifier.fillMaxWidth().wrapContentHeight().background(AppColor.white)) {
            Row(
                modifier = Modifier.fillMaxWidth().background(AppColor.white).padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "头像", fontSize = 16.sp, color = AppColor.black)
                Spacer(modifier = Modifier.weight(1f))
                AsyncImage(
                    model = userInfo.value.avatar,
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier.size(64.dp).clip(CircleShape),
                    contentDescription = ""
                )
            }
            Divider(color = AppColor.light_gray, thickness = 0.4f.dp)
            UserItem("账号", userInfo.value.account)
            UserItem("姓名", userInfo.value.name)
            UserItem("性别", userInfo.value.sex)
            UserItem("电话", userInfo.value.phone)
            UserItem("邮箱", userInfo.value.email)
            UserItem("部门", userInfo.value.department)
            UserItem("职务", userInfo.value.post)
            UserItem("签名", userInfo.value.description)
        }
        Spacer(modifier = Modifier.height(60.dp))
        Button(modifier = Modifier.fillMaxWidth().height(46.dp).padding(horizontal = 60.dp).clip(CircleShape),
            colors = ButtonDefaults.buttonColors(backgroundColor = AppColor.blue),
            onClick = {
                coroutineScope.launch {
                    appPreferences.setLoginState(false)
                    loginState.value = false
                }
            }) {
            Text(
                text = "退出登录",
                fontSize = 16.sp,
                color = AppColor.white
            )
        }
    }
}

@Composable
fun UserItem(title: String, text: String) {
    Row(
        modifier = Modifier.fillMaxWidth().height(50.dp).background(AppColor.white).padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(text = title, fontSize = 16.sp, color = AppColor.black)
        Spacer(modifier = Modifier.weight(1f))
        Text(text = text, fontSize = 16.sp, color = AppColor.black)
    }
    Divider(color = AppColor.light_gray, thickness = 0.4f.dp)
}
