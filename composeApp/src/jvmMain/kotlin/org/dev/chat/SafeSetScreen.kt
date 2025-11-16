package org.dev.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.Divider
import androidx.compose.material.Switch
import androidx.compose.material.SwitchDefaults
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.dev.chat.preferences.appPreferences
import org.dev.chat.theme.AppColor
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@Composable
fun SafeSetScreen() {
    val coroutineScope = rememberCoroutineScope()
    val switchState = remember { mutableStateOf(true) }
    LaunchedEffect(switchState) {
        switchState.value = appPreferences.getSafeSend().first()
    }
    Column(
        modifier = Modifier.fillMaxSize().background(AppColor.gray_bg),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.width(400.dp).wrapContentHeight().background(AppColor.white)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().background(AppColor.white).padding(horizontal = 16.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "消息安全防护", fontSize = 16.sp, color = AppColor.black)
                Spacer(modifier = Modifier.weight(1f))
                Switch(
                    checked = switchState.value,
                    colors = SwitchDefaults.colors(checkedThumbColor = AppColor.blue, checkedTrackColor = AppColor.blue),
                    onCheckedChange = {
                        switchState.value = it
                        coroutineScope.launch {
                            appPreferences.setSafeSend(it)
                        }
                    },
                )
            }
            Divider(color = AppColor.light_gray, thickness = 0.4f.dp)
        }
    }
}
