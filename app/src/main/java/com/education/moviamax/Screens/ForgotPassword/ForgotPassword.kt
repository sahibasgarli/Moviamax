package com.education.moviamax.Screens.ForgotPassword

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.input.key.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.education.moviamax.R
import com.education.moviamax.stateEventControl.ForgotPasswordEvent
import com.education.moviamax.stateEventControl.ForgotPasswordState
import com.education.moviamax.ui.theme.MoviamaxTheme
import kotlinx.coroutines.delay

private val DarkBg = Color(0xFF222222)
private val AccentYellow = Color(0xFFFDE02A)
private val BoxBg = Color(0xFF333333)

@Composable
fun ForgotPasswordScreen(
    state: ForgotPasswordState = ForgotPasswordState(),
    onEvent: (ForgotPasswordEvent) -> Unit = {}
) {
    val digits = remember { mutableStateListOf("", "", "", "") }
    val focusRequesters = remember { List(4) { FocusRequester() } }

    var timerSeconds by remember { mutableIntStateOf(if (state.timerSeconds > 0) state.timerSeconds else 53) }
    var canResend by remember { mutableStateOf(state.canResend) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(timerSeconds) {
        if (timerSeconds > 0) {
            delay(1000L)
            timerSeconds--
        } else {
            canResend = true
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "‹",
                    color = AccentYellow,
                    fontSize = 38.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .clickable { onEvent(ForgotPasswordEvent.OnBackClicked) }
                        .padding(8.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Forgot Password",
                    color = AccentYellow,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            Image(
                painter = painterResource(id = R.drawable.forgotpswd),
                contentDescription = null,
                modifier = Modifier.size(150.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(28.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Code has been send to ",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal
                )
                Text(
                    text = state.phoneNumber,
                    color = AccentYellow,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                for (i in 0 until 4) {
                    val isFocused = digits[i].isNotEmpty() || (i == 0 && digits.all { it.isEmpty() })

                    Box(
                        modifier = Modifier
                            .size(58.dp)
                            .background(BoxBg, shape = RoundedCornerShape(12.dp))
                            .border(
                                border = if (isFocused) BorderStroke(2.dp, AccentYellow) else BorderStroke(0.dp, Color.Transparent),
                                shape = RoundedCornerShape(12.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        BasicTextField(
                            value = digits[i],
                            onValueChange = { newValue ->
                                if (newValue.length <= 1) {
                                    digits[i] = newValue
                                    onEvent(ForgotPasswordEvent.OnDigitEntered(i, newValue))
                                    if (newValue.isNotEmpty() && i < 3) {
                                        focusRequesters[i + 1].requestFocus()
                                    }
                                }
                            },
                            textStyle = TextStyle(
                                color = Color.White,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            ),
                            singleLine = true,
                            cursorBrush = SolidColor(AccentYellow),
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Number,
                                imeAction = if (i == 3) ImeAction.Done else ImeAction.Next
                            ),
                            modifier = Modifier
                                .focusRequester(focusRequesters[i])
                                .onKeyEvent { keyEvent ->
                                    if (keyEvent.type == KeyEventType.KeyDown && keyEvent.key == Key.Backspace) {
                                        if (digits[i].isEmpty() && i > 0) {
                                            digits[i - 1] = ""
                                            focusRequesters[i - 1].requestFocus()
                                            true
                                        } else false
                                    } else false
                                }
                                .fillMaxWidth()
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Resend code in ",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal
                )
                Text(
                    text = if (canResend) "Resend Now" else "${timerSeconds}s",
                    color = AccentYellow,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable(enabled = canResend) {
                        timerSeconds = 60
                        canResend = false
                        onEvent(ForgotPasswordEvent.OnResendCodeClicked)
                    }
                )
            }

            if (errorMessage != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = errorMessage!!,
                    color = Color(0xFFFF5252),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    if (digits.any { it.isBlank() }) {
                        errorMessage = "Please enter the complete verification code!"
                    } else {
                        errorMessage = null
                        onEvent(ForgotPasswordEvent.OnVerifyClicked)
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = AccentYellow,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 40.dp)
                    .height(54.dp)
            ) {
                Text(
                    text = "Verify",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }
        }
    }
}

@Preview(name = "Forgot Password Screen", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun ForgotPasswordScreenPreview() {
    MoviamaxTheme {
        ForgotPasswordScreen()
    }
}
