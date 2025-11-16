package org.dev.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Switch
import androidx.compose.material.SwitchDefaults
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlin_multiplatform_chat.composeapp.generated.resources.Res
import kotlin_multiplatform_chat.composeapp.generated.resources.title_back
import org.dev.chat.preferences.appPreferences
import org.dev.chat.theme.AppColor
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource

@Composable
fun SafeSetScreen(navController: NavController) {
    val coroutineScope = rememberCoroutineScope()
    val switchState = remember { mutableStateOf(true) }
    LaunchedEffect(switchState) {
        switchState.value = appPreferences.getSafeSend().first()
    }
    Column(modifier = Modifier.background(AppColor.gray_bg).fillMaxSize()) {
        TopAppBar(
            modifier = Modifier.fillMaxWidth().align(Alignment.CenterHorizontally),
            contentColor = AppColor.white,
            backgroundColor = AppColor.blue,
            title = {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = "安全设置",
                    textAlign = TextAlign.Center,
                )
            },
            navigationIcon = {
                IconButton(
                    onClick = { navController.popBackStack() }) {
                    Icon(
                        painter = painterResource(Res.drawable.title_back),
                        contentDescription = "",
                        tint = AppColor.white,
                        modifier = Modifier.size(34.dp).padding(2.dp)
                    )
                }
            }
        )
        Column(modifier = Modifier.fillMaxWidth().wrapContentHeight().background(AppColor.white)) {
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
