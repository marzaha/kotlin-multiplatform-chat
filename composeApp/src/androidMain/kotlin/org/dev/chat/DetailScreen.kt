package org.dev.chat

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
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
import kotlin_multiplatform_chat.composeapp.generated.resources.icon_account
import kotlin_multiplatform_chat.composeapp.generated.resources.icon_email
import kotlin_multiplatform_chat.composeapp.generated.resources.icon_phone
import kotlin_multiplatform_chat.composeapp.generated.resources.icon_sign
import kotlin_multiplatform_chat.composeapp.generated.resources.title_back
import coil3.compose.AsyncImage
import org.dev.chat.theme.AppColor
import org.dev.chat.utils.ContactsData
import org.dev.chat.utils.ContactsModel
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

@Composable
fun DetailScreen(userId: String, navController: NavController) {
    val userInfo = remember { mutableStateOf(ContactsModel()) }
    LaunchedEffect(userId) {
        userInfo.value = ContactsData.getContactsById(userId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColor.gray_bg),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopAppBar(
            contentColor = AppColor.white,
            backgroundColor = AppColor.blue,
            title = {
                Text(
                    text = "",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            },
            navigationIcon = {
                IconButton(
                    onClick = { navController.popBackStack() }) {
                    Icon(
                        painter = painterResource(Res.drawable.title_back),
                        contentDescription = "",
                        tint = AppColor.white,
                        modifier = Modifier
                            .size(34.dp)
                            .padding(2.dp)
                    )
                }
            }
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .background(AppColor.blue)
                .padding(vertical = 20.dp)
        ) {
            AsyncImage(
                model = userInfo.value.avatar,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .align(Alignment.CenterHorizontally),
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
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .background(color = AppColor.white, shape = RoundedCornerShape(6.dp))
                    .padding(vertical = 4.dp, horizontal = 8.dp),
                text = "${userInfo.value.department}-${userInfo.value.post}",
                fontSize = 16.sp,
                color = AppColor.blue,
            )
        }
        DetailItem("账号", userInfo.value.userId, Res.drawable.icon_account)
        DetailItem("电话", userInfo.value.phone, Res.drawable.icon_phone)
        DetailItem("邮箱", userInfo.value.email, Res.drawable.icon_email)
        DetailItem("签名", userInfo.value.description, Res.drawable.icon_sign)
        Spacer(modifier = Modifier.height(60.dp))
        Button(modifier = Modifier
            .fillMaxWidth()
            .height(46.dp)
            .padding(horizontal = 60.dp)
            .clip(CircleShape),
            colors = ButtonDefaults.buttonColors(backgroundColor = AppColor.blue),
            onClick = {
                navController.navigate("ChatScreen/${userInfo.value.userId}")
            }) {
            Text(
                text = "发消息",
                fontSize = 16.sp,
                color = AppColor.white
            )
        }
    }
}

@Composable
fun DetailItem(title: String, value: String, imgRes: DrawableResource) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(AppColor.white)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            modifier = Modifier.size(30.dp),
            painter = painterResource(imgRes),
            contentDescription = "",
            colorFilter = ColorFilter.tint(color = AppColor.blue)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = title, fontSize = 16.sp, color = AppColor.black)
        Spacer(modifier = Modifier.weight(1f))
        Text(text = value, fontSize = 16.sp, color = AppColor.dark_gray)
    }
    Divider(color = AppColor.light_gray, thickness = 0.4f.dp)
}
