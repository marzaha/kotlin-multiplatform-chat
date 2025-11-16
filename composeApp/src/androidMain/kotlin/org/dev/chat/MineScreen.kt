package org.dev.chat

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlin_multiplatform_chat.composeapp.generated.resources.Res
import kotlin_multiplatform_chat.composeapp.generated.resources.icon_arrow
import kotlin_multiplatform_chat.composeapp.generated.resources.icon_safe_set
import kotlin_multiplatform_chat.composeapp.generated.resources.icon_setting
import kotlin_multiplatform_chat.composeapp.generated.resources.icon_user_info
import coil3.compose.AsyncImage
import org.dev.chat.preferences.appPreferences
import org.dev.chat.theme.AppColor
import org.dev.chat.utils.ContactsData
import org.dev.chat.utils.ContactsModel
import kotlinx.coroutines.flow.first
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun MineScreen(navController: NavController) {
    val userInfo = remember { mutableStateOf(ContactsModel()) }
    LaunchedEffect(userInfo) {
        val userId = appPreferences.getUserId().first()
        userInfo.value = ContactsData.getContactsById(userId)
    }

    Column(modifier = Modifier.background(AppColor.gray_bg).fillMaxSize()) {
        TopAppBar(
            title = {
                Text(
                    text = "",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            },
            contentColor = AppColor.white,
            backgroundColor = AppColor.blue
        )
        Column(
            modifier = Modifier.fillMaxWidth()
                .wrapContentHeight()
                .background(AppColor.blue)
                .padding(vertical = 20.dp)
        ) {
            AsyncImage(
                model = userInfo.value.avatar,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.size(80.dp).clip(CircleShape).align(Alignment.CenterHorizontally),
                contentDescription = ""
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                text = userInfo.value.name,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = AppColor.white
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                modifier = Modifier.align(Alignment.CenterHorizontally)
                    .background(color = AppColor.white, shape = RoundedCornerShape(6.dp))
                    .padding(vertical = 4.dp, horizontal = 8.dp),
                text = "${userInfo.value.department}-${userInfo.value.post}",
                fontSize = 16.sp,
                color = AppColor.blue,
            )
        }
        MineItem("个人信息", Res.drawable.icon_user_info) { navController.navigate("UserScreen") }
        MineItem("安全设置", Res.drawable.icon_safe_set) { navController.navigate("SafeSetScreen") }
        MineItem("系统设置", Res.drawable.icon_setting) { navController.navigate("SystemSetScreen") }
    }
}

@Composable
fun MineItem(text: String, imgRes: DrawableResource, clickAction: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth().height(60.dp)
            .clickable(onClick = clickAction, indication = null, interactionSource = remember { MutableInteractionSource() })
            .background(AppColor.white)
            .padding(horizontal = 16.dp)
    ) {
        Image(
            modifier = Modifier.size(30.dp),
            painter = painterResource(imgRes),
            contentDescription = "",
            colorFilter = ColorFilter.tint(color = AppColor.blue)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = text, fontSize = 16.sp, color = AppColor.black)
        Spacer(modifier = Modifier.weight(1f))
        Image(
            modifier = Modifier.width(12.dp).height(14.dp)
                .align(Alignment.CenterVertically),
            painter = painterResource(Res.drawable.icon_arrow),
            contentDescription = ""
        )
    }
    Divider(color = AppColor.light_gray, thickness = 0.4f.dp)
}
