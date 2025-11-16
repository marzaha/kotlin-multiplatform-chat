package org.dev.chat

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin_multiplatform_chat.composeapp.generated.resources.Res
import kotlin_multiplatform_chat.composeapp.generated.resources.icon_arrow
import kotlin_multiplatform_chat.composeapp.generated.resources.icon_safe_set
import kotlin_multiplatform_chat.composeapp.generated.resources.icon_setting
import kotlin_multiplatform_chat.composeapp.generated.resources.icon_user_info
import org.dev.chat.preferences.appPreferences
import org.dev.chat.theme.AppColor
import org.dev.chat.utils.ContactsData
import org.dev.chat.utils.ContactsModel
import kotlinx.coroutines.flow.first
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun MineScreen(selectedItem: MutableState<String>) {
    val userInfo = remember { mutableStateOf(ContactsModel()) }
    LaunchedEffect(userInfo) {
        val userId = appPreferences.getUserId().first()
        userInfo.value = ContactsData.getContactsById(userId)
    }

    Column(modifier = Modifier.background(AppColor.gray_bg).fillMaxSize()) {
        MineItem("UserInfo", "个人信息", Res.drawable.icon_user_info, selectedItem) { selectedItem.value = "UserInfo" }
        MineItem("SafeSet", "安全设置", Res.drawable.icon_safe_set, selectedItem) { selectedItem.value = "SafeSet" }
        MineItem("SystemSet", "系统设置", Res.drawable.icon_setting, selectedItem) { selectedItem.value = "SystemSet" }
    }
}

@Composable
fun MineItem(route: String, text: String, imgRes: DrawableResource, selectedItem: MutableState<String>, clickAction: () -> Unit) {
    val backgroundColor = if (selectedItem.value == route) Color.LightGray else Color.Transparent
    Row(
        modifier = Modifier.fillMaxWidth().height(60.dp)
            .clickable(onClick = clickAction)
            .background(backgroundColor)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            modifier = Modifier.size(30.dp),
            painter = painterResource(imgRes),
            contentDescription = "",
            colorFilter = ColorFilter.tint(color = AppColor.blue)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = text,
            fontSize = 16.sp,
            color = AppColor.black,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.weight(1f))
        Image(
            modifier = Modifier.width(12.dp).height(14.dp).align(Alignment.CenterVertically),
            painter = painterResource(Res.drawable.icon_arrow),
            contentDescription = ""
        )
    }
    Divider(color = AppColor.light_gray, thickness = 0.4f.dp)
}
