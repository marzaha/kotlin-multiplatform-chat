package org.dev.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import org.dev.chat.theme.AppColor
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * Toast组件
 */
@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun MessageToast(isShow: MutableState<Boolean> = mutableStateOf(false), message: String) {
    val coroutineScope = rememberCoroutineScope()
    if (isShow.value) {
        Dialog(
            onDismissRequest = { isShow.value = false },
            properties = DialogProperties(
                scrimColor = Color.Transparent
            )
        ) {
            Box(
                modifier = Modifier.clip(RoundedCornerShape(6.dp)).background(AppColor.toast_bg),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    modifier = Modifier.padding(8.dp).align(Alignment.BottomCenter),
                    text = message,
                    fontSize = 16.sp,
                    color = AppColor.white
                )
            }
        }
        coroutineScope.launch {
            delay(1000)
            isShow.value = false
        }
    }
}