package org.dev.chat

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import kotlin_multiplatform_chat.composeapp.generated.resources.Res
import kotlin_multiplatform_chat.composeapp.generated.resources.icon_arrow
import org.dev.chat.theme.AppColor
import org.dev.chat.utils.ContactsData
import org.dev.chat.utils.ContactsModel
import org.jetbrains.compose.resources.painterResource

@Composable
fun ContactsScreen(selectedID: MutableState<String>) {
    val contactsList = remember { mutableStateOf(listOf<ContactsModel>()) }
    LaunchedEffect(contactsList.value) {
        contactsList.value = ContactsData.getContactsList()
    }

    Column(modifier = Modifier.background(AppColor.white).fillMaxSize()) {
        LazyColumn(Modifier.background(AppColor.white)) {
            itemsIndexed(contactsList.value) { index, itemData ->
                ContactsListItem(itemData, selectedID)
                Divider(color = AppColor.light_gray, thickness = 0.4f.dp)
            }
        }
    }
}

@Composable
fun ContactsListItem(contactsModel: ContactsModel, selectedID: MutableState<String>) {
    val backgroundColor = if (selectedID.value == contactsModel.userId) Color.LightGray else Color.Transparent
    Row(
        modifier = Modifier.fillMaxWidth().background(backgroundColor)
            .clickable { selectedID.value = contactsModel.userId }
            .padding(10.dp)
    ) {
        AsyncImage(
            model = contactsModel.avatar,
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
            Text(
                text = contactsModel.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = AppColor.black
            )
            Text(
                text = "${contactsModel.department}-${contactsModel.post}",
                textAlign = TextAlign.End,
                fontSize = 14.sp,
                color = AppColor.dark_gray
            )
        }
        Image(
            modifier = Modifier.width(12.dp).height(14.dp).align(Alignment.CenterVertically),
            painter = painterResource(Res.drawable.icon_arrow),
            contentDescription = ""
        )
    }
}