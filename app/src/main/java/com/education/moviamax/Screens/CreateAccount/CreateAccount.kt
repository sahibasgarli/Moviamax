package com.education.moviamax.Screens.CreateAccount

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
import com.education.moviamax.stateEventControl.CreateAccountEvent
import com.education.moviamax.stateEventControl.CreateAccountState
import com.education.moviamax.ui.theme.MoviamaxTheme

private val DarkBg = Color(0xFF222222)
private val AccentYellow = Color(0xFFFDE02A)
private val InputBg = Color(0xFF1A1A1A)

@Composable
fun CreateAccountScreen(
    state: CreateAccountState = CreateAccountState(),
    onEvent: (CreateAccountEvent) -> Unit = {}
) {
    var localEmail by remember { mutableStateOf(state.emailText) }
    var localPassword by remember { mutableStateOf(state.passwordText) }
    var localIsPasswordVisible by remember { mutableStateOf(state.isPasswordVisible) }
    var localRememberMe by remember { mutableStateOf(state.rememberMe) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(state) {
        localEmail = state.emailText
        localPassword = state.passwordText
        localIsPasswordVisible = state.isPasswordVisible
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
                .padding(bottom = 210.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, top = 36.dp)
            ) {
                Text(
                    text = "‹",
                    color = AccentYellow,
                    fontSize = 38.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .clickable { onEvent(CreateAccountEvent.OnBackClicked) }
                        .padding(8.dp)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Image(
                painter = painterResource(id = R.drawable.createaccount),
                contentDescription = null,
                modifier = Modifier.size(110.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Create your account",
                color = AccentYellow,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(24.dp))

            CustomInputField(
                value = localEmail,
                onValueChange = { newEmail ->
                    localEmail = newEmail
                    onEvent(CreateAccountEvent.OnEmailChanged(newEmail))
                },
                placeholder = "Email",
                leadingIconRes = R.drawable.mail,
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            )

            Spacer(modifier = Modifier.height(14.dp))

            CustomInputField(
                value = localPassword,
                onValueChange = { newPassword ->
                    localPassword = newPassword
                    onEvent(CreateAccountEvent.OnPasswordChanged(newPassword))
                },
                placeholder = "Password",
                leadingIconRes = R.drawable.lock1,
                trailingIconRes = if (localIsPasswordVisible) R.drawable.eye_open_ else R.drawable.eye,
                isPassword = true,
                isPasswordVisible = localIsPasswordVisible,
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done,
                onTrailingIconClick = {
                    localIsPasswordVisible = !localIsPasswordVisible
                    onEvent(CreateAccountEvent.OnTogglePasswordVisibility)
                }
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clickable {
                        localRememberMe = !localRememberMe
                        onEvent(CreateAccountEvent.OnRememberMeToggled)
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

            val displayError = state.errorMessage ?: errorMessage
            if (displayError != null) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = displayError,
                    color = Color(0xFFFF5252),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    if (localEmail.isBlank() || localPassword.isBlank()) {
                        errorMessage = "Email and Password cannot be empty!"
                    } else {
                        errorMessage = null
                        onEvent(CreateAccountEvent.OnSignUpClicked)
                    }
                },
                enabled = !state.isLoading,
                colors = ButtonDefaults.buttonColors(
                    containerColor = AccentYellow,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp)
                    .height(52.dp)
            ) {
                if (state.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = Color.Black,
                        strokeWidth = 2.5.dp
                    )
                } else {
                    Text(
                        text = "Sign up",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .align(Alignment.BottomCenter)
        ) {
            Image(
                painter = painterResource(id = R.drawable.tickt),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 32.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(1.dp)
                            .background(Color.Black.copy(alpha = 0.25f))
                    )
                    Text(
                        text = "  or continue with  ",
                        color = Color.Black.copy(alpha = 0.7f),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(1.dp)
                            .background(Color.Black.copy(alpha = 0.25f))
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    SocialIconButton(
                        iconRes = R.drawable.google,
                        onClick = { onEvent(CreateAccountEvent.OnGoogleSignUpClicked) }
                    )
                    SocialIconButton(
                        iconRes = R.drawable.facebook,
                        onClick = { onEvent(CreateAccountEvent.OnFacebookSignUpClicked) }
                    )
                    SocialIconButton(
                        iconRes = R.drawable.apple,
                        onClick = { onEvent(CreateAccountEvent.OnAppleSignUpClicked) }
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Already have an account ? ",
                        color = Color.Black.copy(alpha = 0.8f),
                        fontSize = 13.sp
                    )
                    Text(
                        text = "Sign in",
                        color = Color.Black,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable { onEvent(CreateAccountEvent.OnSignInClicked) }
                    )
                }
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
            .padding(horizontal = 32.dp)
            .height(54.dp)
    )
}

@Composable
private fun SocialIconButton(
    iconRes: Int,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(56.dp, 44.dp)
            .background(Color(0xFF2A2A2A), shape = RoundedCornerShape(12.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Preview(name = "Create Account Screen", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun CreateAccountScreenPreview() {
    MoviamaxTheme {
        CreateAccountScreen()
    }
}
