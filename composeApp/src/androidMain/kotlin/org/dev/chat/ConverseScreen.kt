package org.dev.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import kotlinx.coroutines.flow.first
import org.dev.chat.db.AppDatabase
import org.dev.chat.db.model.ConverseModel
import org.dev.chat.preferences.appPreferences
import org.dev.chat.theme.AppColor
import org.dev.chat.utils.ContactsData
import org.dev.chat.utils.ContactsModel
import org.dev.chat.utils.toDateStr

@Composable
fun ConverseScreen(navController: NavController) {
    val myUserId = remember { mutableStateOf("") }
    val converseList = remember { mutableStateOf(listOf<ConverseModel>()) }
    LaunchedEffect(converseList.value) {
        myUserId.value = appPreferences.getUserId().first()
        converseList.value = AppDatabase.getInstance().getConverseDao().queryConverseList(myUserId.value)
    }

    Column(
        modifier = Modifier.background(AppColor.gray_bg)
            .fillMaxSize()
    ) {
        TopAppBar(
            title = {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "消息",
                    textAlign = TextAlign.Center
                )
            },
            contentColor = AppColor.white,
            backgroundColor = AppColor.blue
        )
        LazyColumn(Modifier.background(AppColor.white)) {
            itemsIndexed(converseList.value) { index, itemData ->
                ConverseListItem(navController, itemData)
                Divider(color = AppColor.light_gray, thickness = 0.4f.dp)
            }
        }
    }
}

@Composable
fun ConverseListItem(navController: NavController, itemData: ConverseModel) {
    val userInfo = remember { mutableStateOf(ContactsModel()) }
    LaunchedEffect(userInfo) {
        userInfo.value = ContactsData.getContactsById(itemData.targetID)
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .clickable {
                navController.navigate("ChatScreen/${itemData.targetID}")
            }
    ) {
        AsyncImage(
            model = userInfo.value.avatar,
            contentDescription = "remote image",
            contentScale = ContentScale.FillBounds,
            alignment = Alignment.Center,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .align(Alignment.CenterVertically)
                .padding(10.dp, 0.dp, 10.dp, 0.dp)
        ) {
            Row {
                Text(
                    text = userInfo.value.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColor.black
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = itemData.lastTime!!.toDateStr(),
                    fontSize = 14.sp,
                    color = AppColor.dark_gray,
                )
            }
            Text(
                text = itemData.lastMessage!!,
                textAlign = TextAlign.End,
                fontSize = 14.sp,
                color = AppColor.light_gray
            )
        }
    }
}