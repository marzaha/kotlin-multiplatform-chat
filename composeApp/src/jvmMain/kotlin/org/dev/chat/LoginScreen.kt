package org.dev.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.dev.chat.preferences.appPreferences
import org.dev.chat.theme.AppColor
import org.dev.chat.utils.ContactsData
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(loginState: MutableState<Boolean>) {
    val coroutineScope = rememberCoroutineScope()
    val account = rememberSaveable { mutableStateOf("") }
    val password = rememberSaveable { mutableStateOf("") }
    val showToast = rememberSaveable { mutableStateOf(false) }
    val toastMessage = rememberSaveable { mutableStateOf("") }
    LaunchedEffect(account) {
        account.value = appPreferences.getUserId().first()
    }
    Box(
        modifier = Modifier.fillMaxSize().background(AppColor.gray_bg),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier.width(400.dp).wrapContentHeight()
                .clip(RoundedCornerShape(16.dp))
                .background(AppColor.white)

                .padding(30.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().wrapContentHeight(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(40.dp))
                Text(
                    text = "用户登录",
                    fontSize = 22.sp,
                    color = AppColor.black,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(60.dp))
                Box(
                    modifier = Modifier.clip(RoundedCornerShape(16.dp)).background(AppColor.gray_bg)
                ) {
                    TextField(
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.textFieldColors(
                            backgroundColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            cursorColor = Color.Black,
                            textColor = Color.Black
                        ),
                        value = account.value,
                        textStyle = TextStyle(fontSize = 16.sp),
                        placeholder = { Text(text = "账号") },
                        singleLine = true,
                        onValueChange = {
                            account.value = it
                        },
                    )
                }
                Spacer(modifier = Modifier.height(20.dp))
                Box(modifier = Modifier.clip(RoundedCornerShape(16.dp)).background(AppColor.gray_bg)) {
                    TextField(
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.textFieldColors(
                            backgroundColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            cursorColor = Color.Black,
                            textColor = Color.Black
                        ),
                        value = password.value,
                        textStyle = TextStyle(fontSize = 16.sp),
                        placeholder = { Text(text = "密码") },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        onValueChange = {
                            password.value = it
                        },
                    )
                }
                Spacer(modifier = Modifier.height(20.dp))
                Button(modifier = Modifier.fillMaxWidth().height(46.dp).clip(CircleShape),
                    colors = ButtonDefaults.buttonColors(backgroundColor = AppColor.blue),
                    onClick = {
                        if (account.value.isEmpty()) {
                            showToast.value = true
                            toastMessage.value = "请输入账号"
                            return@Button
                        }
                        if (password.value.isEmpty()) {
                            showToast.value = true
                            toastMessage.value = "请输入密码"
                            return@Button
                        }
                        coroutineScope.launch {
                            val loginResult = ContactsData.checkLogin(account.value, password.value)
                            if (loginResult) {
                                appPreferences.setLoginState(true)
                                appPreferences.setUserId(account.value)
                                loginState.value = true
                            } else {
                                showToast.value = true
                                toastMessage.value = "登录失败"
                            }
                        }
                    }) {
                    Text(
                        text = "登录",
                        fontSize = 16.sp,
                        color = AppColor.white
                    )
                }
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
        MessageToast(showToast, toastMessage.value)
    }
}


