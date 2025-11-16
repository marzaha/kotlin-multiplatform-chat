package org.dev.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.AlertDialog
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.dev.chat.theme.AppColor

@Composable
fun MessageDialog(
    isShow: MutableState<Boolean>,
    message: String,
    title: String = "提示",
    cancelText: String = "取消",
    confirmText: String = "确定",
    confirmClick: () -> Unit
) {
    if (isShow.value) {
        AlertDialog(
            modifier = Modifier.width(400.dp).height(240.dp).clip(RoundedCornerShape(10.dp)).background(Color.White),
            onDismissRequest = { isShow.value = true },
            title = { Text(text = title, color = Color.DarkGray, fontSize = 18.sp, fontWeight = FontWeight.Bold) },
            text = { Text(text = message, color = Color.DarkGray, fontSize = 16.sp) },
            buttons = {
                Box(
                    modifier = Modifier.fillMaxWidth().fillMaxHeight(0.4f),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    Row(modifier = Modifier.padding(horizontal = 20.dp)) {
                        Button(modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(backgroundColor = Color.DarkGray),
                            onClick = { isShow.value = false }
                        ) {
                            Text(text = cancelText, fontSize = 14.sp, color = Color.White)
                        }
                        Spacer(modifier = Modifier.width(20.dp))
                        Button(modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(backgroundColor = AppColor.blue),
                            onClick = {
                                isShow.value = false
                                confirmClick.invoke()
                            }) {
                            Text(
                                text = confirmText, fontSize = 14.sp, color = Color.White
                            )
                        }
                    }
                }
            }
        )
    }
}