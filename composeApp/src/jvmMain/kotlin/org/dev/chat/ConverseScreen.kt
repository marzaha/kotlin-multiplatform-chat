package org.dev.chat

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.PointerMatcher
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.onClick
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Divider
import androidx.compose.material.DropdownMenu
import androidx.compose.material.DropdownMenuItem
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.PointerButton
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import org.dev.chat.db.AppDatabase
import org.dev.chat.db.model.ConverseModel
import org.dev.chat.preferences.appPreferences
import org.dev.chat.theme.AppColor
import org.dev.chat.utils.ContactsData
import org.dev.chat.utils.ContactsModel
import org.dev.chat.utils.toDateStr
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@Composable
fun ConverseScreen(selectedID: MutableState<String>) {
    val converseList = remember { mutableStateOf(listOf<ConverseModel>()) }
    LaunchedEffect(selectedID) {
        val myUserId = appPreferences.getUserId().first()
        converseList.value = AppDatabase.getInstance().getConverseDao().queryConverseList(myUserId)
    }

    Column(modifier = Modifier.background(AppColor.gray_bg).fillMaxSize()) {
        LazyColumn(Modifier.background(AppColor.white)) {
            itemsIndexed(converseList.value) { index, itemData ->
                ConverseListItem(itemData, selectedID, converseList)
                Divider(color = AppColor.light_gray, thickness = 0.4f.dp)
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ConverseListItem(itemData: ConverseModel, selectedID: MutableState<String>, converseList: MutableState<List<ConverseModel>>) {
    val coroutineScope = rememberCoroutineScope()
    val userInfo = remember { mutableStateOf(ContactsModel()) }
    val showMenuTag = rememberSaveable { mutableStateOf("") }
    val showToast = rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(userInfo) {
        userInfo.value = ContactsData.getContactsById(itemData.targetID)
    }

    val backgroundColor = if (selectedID.value == itemData.targetID) Color.LightGray else Color.Transparent
    Row(
        modifier = Modifier.fillMaxWidth().background(backgroundColor).padding(10.dp)
            .onClick(
                matcher = PointerMatcher.mouse(PointerButton.Secondary),
                keyboardModifiers = { true },
                onClick = { showMenuTag.value = itemData.targetID }
            )
            .onClick {
                selectedID.value = itemData.targetID
            }
    ) {
        AsyncImage(
            model = userInfo.value.avatar,
            contentDescription = "remote image",
            contentScale = ContentScale.FillBounds,
            alignment = Alignment.Center,
            modifier = Modifier.size(40.dp).clip(CircleShape)
        )
        Column(
            modifier = Modifier.weight(1f)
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
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = itemData.lastMessage!!,
                textAlign = TextAlign.End,
                fontSize = 14.sp,
                color = AppColor.dark_gray
            )
        }
        DropdownMenu(modifier = Modifier.width(100.dp).align(Alignment.Bottom),
            expanded = (showMenuTag.value == itemData.targetID),
            offset = DpOffset(100.dp, 10.dp),
            onDismissRequest = { showMenuTag.value = "" }) {
            DropdownMenuItem(
                content = { Text("删除聊天") },
                onClick = {
                    coroutineScope.launch {
                        AppDatabase.getInstance().getConverseDao().deleteConverse(itemData.userID!!, itemData.targetID)
                        val myUserId = appPreferences.getUserId().first()
                        converseList.value = AppDatabase.getInstance().getConverseDao().queryConverseList(myUserId)
                        showMenuTag.value = ""
                    }
                }
            )
            Divider(color = AppColor.gray_divider)
            DropdownMenuItem(
                content = { Text("置顶文件") },
                onClick = {
                    showToast.value = true
                    showMenuTag.value = ""
                }
            )
        }
    }
    MessageToast(showToast, "暂未实现")
}