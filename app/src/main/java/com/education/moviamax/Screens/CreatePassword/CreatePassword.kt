package com.education.moviamax.Screens.CreatePassword

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.education.moviamax.R
import com.education.moviamax.stateEventControl.CreatePasswordEvent
import com.education.moviamax.stateEventControl.CreatePasswordState
import com.education.moviamax.ui.theme.MoviamaxTheme

private val DarkBg = Color(0xFF222222)
private val AccentYellow = Color(0xFFFDE02A)
private val InputBg = Color(0xFF1A1A1A)

@Composable
fun CreatePasswordScreen(
    state: CreatePasswordState = CreatePasswordState(),
    onEvent: (CreatePasswordEvent) -> Unit = {}
) {
    var localNewPassword by remember { mutableStateOf(state.newPasswordText) }
    var localConfirmPassword by remember { mutableStateOf(state.confirmPasswordText) }
    var localIsNewPasswordVisible by remember { mutableStateOf(state.isNewPasswordVisible) }
    var localIsConfirmPasswordVisible by remember { mutableStateOf(state.isConfirmPasswordVisible) }
    var localRememberMe by remember { mutableStateOf(state.rememberMe) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(state) {
        localNewPassword = state.newPasswordText
        localConfirmPassword = state.confirmPasswordText
        localIsNewPasswordVisible = state.isNewPasswordVisible
        localIsConfirmPasswordVisible = state.isConfirmPasswordVisible
        localRememberMe = state.rememberMe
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
                        .clickable { onEvent(CreatePasswordEvent.OnBackClicked) }
                        .padding(8.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Create New Password",
                    color = AccentYellow,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            Image(
                painter = painterResource(id = R.drawable.createpassword),
                contentDescription = null,
                modifier = Modifier.size(150.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Create Your New Password",
                color = AccentYellow,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(28.dp))

            CustomInputField(
                value = localNewPassword,
                onValueChange = { newPassword ->
                    localNewPassword = newPassword
                    onEvent(CreatePasswordEvent.OnNewPasswordChanged(newPassword))
                },
                placeholder = "New Password",
                leadingIconRes = R.drawable.lock1,
                trailingIconRes = if (localIsNewPasswordVisible) R.drawable.eye_open_ else R.drawable.eye,
                isPassword = true,
                isPasswordVisible = localIsNewPasswordVisible,
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Next,
                onTrailingIconClick = {
                    localIsNewPasswordVisible = !localIsNewPasswordVisible
                    onEvent(CreatePasswordEvent.OnToggleNewPasswordVisibility)
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            CustomInputField(
                value = localConfirmPassword,
                onValueChange = { confirmPassword ->
                    localConfirmPassword = confirmPassword
                    onEvent(CreatePasswordEvent.OnConfirmPasswordChanged(confirmPassword))
                },
                placeholder = "Confirm Password",
                leadingIconRes = R.drawable.lock1,
                trailingIconRes = if (localIsConfirmPasswordVisible) R.drawable.eye_open_ else R.drawable.eye,
                isPassword = true,
                isPasswordVisible = localIsConfirmPasswordVisible,
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done,
                onTrailingIconClick = {
                    localIsConfirmPasswordVisible = !localIsConfirmPasswordVisible
                    onEvent(CreatePasswordEvent.OnToggleConfirmPasswordVisibility)
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clickable {
                        localRememberMe = !localRememberMe
                        onEvent(CreatePasswordEvent.OnRememberMeToggled)
                    }
                    .padding(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .background(
                            color = if (localRememberMe) AccentYellow else Color(0xFF333333),
                            shape = RoundedCornerShape(4.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (localRememberMe) {
                        Text(
                            text = "✓",
                            color = Color.Black,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Remember me",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            if (errorMessage != null) {
                Spacer(modifier = Modifier.height(4.dp))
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
                    if (localNewPassword.isBlank() || localConfirmPassword.isBlank()) {
                        errorMessage = "Passwords cannot be empty!"
                    } else if (localNewPassword != localConfirmPassword) {
                        errorMessage = "Passwords do not match!"
                    } else {
                        errorMessage = null
                        onEvent(CreatePasswordEvent.OnContinueClicked)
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
                    text = "Continue",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }
        }
    }
}

@Composable
private fun CustomInputField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIconRes: Int,
    trailingIconRes: Int? = null,
    isPassword: Boolean = false,
    isPasswordVisible: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    onTrailingIconClick: () -> Unit = {}
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
            imeAction = imeAction
        ),
        textStyle = TextStyle(
            color = AccentYellow,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        ),
        placeholder = {
            Text(
                text = placeholder,
                color = AccentYellow.copy(alpha = 0.7f),
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        },
        leadingIcon = {
            Image(
                painter = painterResource(id = leadingIconRes),
                contentDescription = null,
                modifier = Modifier.size(22.dp)
            )
        },
        trailingIcon = if (trailingIconRes != null) {
            {
                IconButton(onClick = onTrailingIconClick) {
                    Image(
                        painter = painterResource(id = trailingIconRes),
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        } else null,
        visualTransformation = if (isPassword && !isPasswordVisible) PasswordVisualTransformation() else VisualTransformation.None,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = InputBg,
            unfocusedContainerColor = InputBg,
            disabledContainerColor = InputBg,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            cursorColor = AccentYellow
        ),
        shape = RoundedCornerShape(50),
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
    )
}

@Preview(name = "Create Password Screen", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun CreatePasswordScreenPreview() {
    MoviamaxTheme {
        CreatePasswordScreen()
    }
}
