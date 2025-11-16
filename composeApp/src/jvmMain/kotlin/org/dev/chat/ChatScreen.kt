package org.dev.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import org.dev.chat.db.AppDatabase
import org.dev.chat.db.model.ConverseModel
import org.dev.chat.db.model.MessageModel
import org.dev.chat.preferences.appPreferences
import org.dev.chat.theme.AppColor
import org.dev.chat.utils.ContactsData
import org.dev.chat.utils.ContactsModel
import org.dev.chat.utils.randomMessage
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@Composable
fun ChatScreen(targetId: String) {
    if (targetId.isEmpty()) {
        return
    }

    val coroutineScope = rememberCoroutineScope()
    val scrollState = rememberLazyListState()
    val message = remember { mutableStateOf("") }

    val targetInfo = remember { mutableStateOf(ContactsModel()) }
    val myUserId = remember { mutableStateOf("") }
    val messageList = remember { mutableStateOf(listOf<MessageModel>()) }

    LaunchedEffect(targetId) {
        myUserId.value = appPreferences.getUserId().first()
        targetInfo.value = ContactsData.getContactsById(targetId)
        messageList.value = AppDatabase.getInstance().getMessageDao().queryMessageList(myUserId.value, targetId)
    }

    LaunchedEffect(messageList.value.size) {
        scrollState.animateScrollToItem(scrollState.layoutInfo.totalItemsCount)
    }

    Column(modifier = Modifier.background(AppColor.white).fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.background(AppColor.gray_bg).weight(1f),
            state = scrollState
        ) {
            itemsIndexed(messageList.value) { index, itemData ->
                if (myUserId.value == itemData.senderID) {
                    SendTextItem(itemData)
                } else {
                    ReceiveTextItem(itemData)
                }
            }
        }
        Divider(color = AppColor.gray_divider, thickness = 0.6f.dp)
        Column(modifier = Modifier.fillMaxWidth().background(AppColor.gray_bg).padding(14.dp)) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier.weight(1f)
                        .padding(end = 10.dp)
                        .align(Alignment.CenterVertically)
                        .clip(RoundedCornerShape(10.dp))
                        .background(AppColor.white)
                ) {
                    TextField(
                        modifier = Modifier.fillMaxWidth().align(Alignment.Center),
                        colors = TextFieldDefaults.textFieldColors(
                            backgroundColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            cursorColor = Color.Black,
                            textColor = Color.Black
                        ),
                        value = message.value,
                        textStyle = TextStyle(fontSize = 16.sp),
                        placeholder = { Text(text = "请输入") },
                        onValueChange = { message.value = it },
                    )
                }
                Button(
                    modifier = Modifier.width(46.dp).height(28.dp).align(Alignment.CenterVertically),
                    colors = ButtonDefaults.buttonColors(backgroundColor = AppColor.blue),
                    contentPadding = PaddingValues(0.dp),
                    enabled = message.value.isNotEmpty(),
                    onClick = {
                        coroutineScope.launch {
                            val messageModel = MessageModel()
                            messageModel.senderID = myUserId.value
                            messageModel.receiverID = targetInfo.value.userId
                            messageModel.messageTime = System.currentTimeMillis()
                            messageModel.messageType = 1
                            messageModel.messageTextContent = message.value
                            AppDatabase.getInstance().getMessageDao().insertMessage(messageModel)
                            autoReplyMessage(targetInfo.value.userId, myUserId.value)
                            message.value = ""
                            messageList.value = AppDatabase.getInstance().getMessageDao().queryMessageList(myUserId.value, targetId)
                        }
                    }) {
                    Text(
                        text = "发送",
                        fontSize = 16.sp,
                        color = AppColor.white
                    )
                }
            }
        }
    }
}

suspend fun autoReplyMessage(senderID: String, receiveID: String) {
    val messageModel = MessageModel()
    messageModel.senderID = senderID
    messageModel.receiverID = receiveID
    messageModel.messageTime = System.currentTimeMillis()
    messageModel.messageType = 1
    messageModel.messageTextContent = randomMessage()
    AppDatabase.getInstance().getMessageDao().insertMessage(messageModel)

    val converseModel = ConverseModel()
    converseModel.userID = receiveID
    converseModel.targetID = senderID
    converseModel.lastMessage = messageModel.messageTextContent
    converseModel.lastTime = System.currentTimeMillis()
    AppDatabase.getInstance().getConverseDao().insertConverse(converseModel)
}

@Composable
fun SendTextItem(itemData: MessageModel) {
    val avatarUrl = remember { mutableStateOf("") }
    LaunchedEffect(avatarUrl) {
        avatarUrl.value = ContactsData.getAvatarById(itemData.senderID!!)
    }
    Row(
        modifier = Modifier.fillMaxWidth().padding(start = 60.dp, top = 14.dp, end = 14.dp, bottom = 14.dp),
        horizontalArrangement = Arrangement.End
    ) {
        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.BottomEnd
        ) {
            Text(
                modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(AppColor.blue).padding(10.dp),
                text = itemData.messageTextContent ?: "",
                fontSize = 16.sp,
                color = AppColor.black
            )
        }
        Spacer(modifier = Modifier.width(10.dp))
        AsyncImage(
            model = avatarUrl.value,
            contentDescription = "remote image",
            contentScale = ContentScale.FillBounds,
            alignment = Alignment.Center,
            modifier = Modifier.size(40.dp).clip(CircleShape)
        )
    }
}

@Composable
fun ReceiveTextItem(itemData: MessageModel) {
    val avatarUrl = remember { mutableStateOf("") }
    LaunchedEffect(avatarUrl) {
        avatarUrl.value = ContactsData.getAvatarById(itemData.senderID!!)
    }
    Row(
        horizontalArrangement = Arrangement.Start,
        modifier = Modifier.fillMaxWidth().padding(start = 14.dp, top = 14.dp, end = 60.dp, bottom = 14.dp)
    ) {
        AsyncImage(
            model = avatarUrl.value,
            contentDescription = "remote image",
            contentScale = ContentScale.FillBounds,
            alignment = Alignment.Center,
            modifier = Modifier.size(40.dp).clip(CircleShape)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.BottomStart
        ) {
            Text(
                modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(AppColor.white).padding(10.dp),
                text = itemData.messageTextContent!!,
                fontSize = 16.sp,
                color = AppColor.black
            )
        }
    }
}